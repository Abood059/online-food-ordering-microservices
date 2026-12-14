package com.foodordering.order.service;

import com.foodordering.order.dto.*;
import com.foodordering.order.messaging.OrderEventPublisher;
import com.foodordering.order.model.Order;
import com.foodordering.order.model.OrderLineItem;
import com.foodordering.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.*;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;
    private final OrderEventPublisher eventPublisher;

    @Value("${services.customer-url}")
    private String customerServiceUrl;

    @Value("${services.restaurant-url}")
    private String restaurantServiceUrl;

    @Value("${services.payment-url}")
    private String paymentServiceUrl;

    public OrderService(OrderRepository orderRepository,
                        RestTemplate restTemplate,
                        OrderEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.restTemplate = restTemplate;
        this.eventPublisher = eventPublisher;
    }

    public OrderResponse createOrder(CreateOrderRequest request) {
        CustomerSummaryDto customer = fetchCustomer(request.getCustomerId());
        if (customer == null || !customer.isAccountActive()) {
            throw new IllegalArgumentException("Customer not found or account is inactive");
        }

        ValidateItemsResponse menuValidation = validateRestaurantItems(request.getRestaurantId(), request.getItems());
        if (menuValidation == null || !menuValidation.isAllAvailable()) {
            throw new IllegalArgumentException("One or more requested menu items are unavailable");
        }

        String orderId = "ord-2025-" + UUID.randomUUID().toString().substring(0, 6);
        Order order = new Order();
        order.setOrderId(orderId);
        order.setCustomerId(customer.getCustomerId());
        order.setCustomerName(customer.getFullName());
        order.setRestaurantId(request.getRestaurantId());
        order.setDeliveryAddress(customer.getDeliveryAddress());
        order.setTotalPrice(menuValidation.getTotalAmount());
        order.setStatus("PENDING_PAYMENT");
        order.setDiscountCode(request.getDiscountCode());
        order.setPaymentToken("tok-" + UUID.randomUUID().toString().substring(0, 8));

        Map<String, Integer> qtyMap = new HashMap<>();
        for (OrderItemRequest itemReq : request.getItems()) {
            qtyMap.put(itemReq.getMenuItemId(), itemReq.getQuantity());
        }

        List<OrderLineItem> lineItems = new ArrayList<>();
        List<OrderItemEventDto> eventItems = new ArrayList<>();
        for (ValidatedItemDto validated : menuValidation.getValidatedItems()) {
            int qty = qtyMap.getOrDefault(validated.getMenuItemId(), 1);
            lineItems.add(new OrderLineItem(
                    validated.getMenuItemId(),
                    validated.getName(),
                    validated.getUnitPrice(),
                    qty,
                    order
            ));
            eventItems.add(new OrderItemEventDto(validated.getMenuItemId(), validated.getName(), qty));
        }
        order.setItems(lineItems);
        order = orderRepository.save(order);

        PaymentChargeResponse paymentResponse = chargePayment(order);
        if (paymentResponse == null || !"SUCCEEDED".equals(paymentResponse.getStatus())) {
            order.setStatus("PAYMENT_FAILED");
            orderRepository.save(order);
            throw new IllegalStateException("Payment failed for order " + orderId);
        }

        order.setTransactionId(paymentResponse.getTransactionId());
        order.setStatus("PAID");
        orderRepository.save(order);

        OrderPaidPayload payload = new OrderPaidPayload(
                order.getOrderId(),
                order.getRestaurantId(),
                order.getCustomerName(),
                order.getDeliveryAddress(),
                eventItems
        );
        OrderPaidEvent event = new OrderPaidEvent(
                "evt-" + UUID.randomUUID().toString().substring(0, 8),
                "OrderPaidEvent",
                Instant.now().toString(),
                payload
        );
        eventPublisher.publishOrderPaid(event);

        return toResponse(order);
    }

    public void handleOrderReady(OrderReadyEvent event) {
        if (event == null || event.getOrderId() == null) {
            return;
        }
        orderRepository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus("READY_FOR_DELIVERY");
            orderRepository.save(order);
        });
    }

    public void handleOrderDelivered(OrderDeliveredEvent event) {
        if (event == null || event.getOrderId() == null) {
            return;
        }
        orderRepository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus("DELIVERED");
            order.setDriverId(event.getDriverId());
            order.setDeliveredAt(event.getDeliveredAt());
            orderRepository.save(order);
        });
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream().map(this::toResponse).toList();
    }

    public Optional<OrderResponse> getOrderById(String orderId) {
        return orderRepository.findById(orderId).map(this::toResponse);
    }

    private CustomerSummaryDto fetchCustomer(String customerId) {
        String url = customerServiceUrl + "/api/v1/customers/" + customerId;
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Correlation-ID", "req-" + UUID.randomUUID().toString().substring(0, 8));
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        try {
            ResponseEntity<CustomerSummaryDto> response = restTemplate.exchange(
                    url, HttpMethod.GET, entity, CustomerSummaryDto.class);
            return response.getBody();
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    private ValidateItemsResponse validateRestaurantItems(String restaurantId, List<OrderItemRequest> items) {
        String url = restaurantServiceUrl + "/api/v1/restaurants/" + restaurantId + "/validate-items";
        ValidateItemsRequest req = new ValidateItemsRequest(items);
        return restTemplate.postForObject(url, req, ValidateItemsResponse.class);
    }

    private PaymentChargeResponse chargePayment(Order order) {
        String url = paymentServiceUrl + "/api/v1/payments/charge";
        PaymentChargeRequest req = new PaymentChargeRequest(
                order.getOrderId(),
                order.getCustomerId(),
                order.getTotalPrice(),
                "ILS"
        );
        try {
            return restTemplate.postForObject(url, req, PaymentChargeResponse.class);
        } catch (HttpClientErrorException e) {
            return null;
        }
    }

    private OrderResponse toResponse(Order order) {
        List<OrderItemEventDto> items = order.getItems().stream()
                .map(i -> new OrderItemEventDto(i.getMenuItemId(), i.getName(), i.getQuantity()))
                .toList();
        return new OrderResponse(
                order.getOrderId(),
                order.getCustomerId(),
                order.getCustomerName(),
                order.getRestaurantId(),
                order.getDeliveryAddress(),
                order.getTotalPrice(),
                order.getStatus(),
                order.getTransactionId(),
                order.getDriverId(),
                order.getDeliveredAt(),
                items
        );
    }
}
