package com.foodordering.order.dto;

import java.math.BigDecimal;
import java.util.List;

public class OrderResponse {
    private String orderId;
    private String customerId;
    private String customerName;
    private String restaurantId;
    private String deliveryAddress;
    private BigDecimal totalPrice;
    private String status;
    private String transactionId;
    private String driverId;
    private String deliveredAt;
    private List<OrderItemEventDto> items;

    public OrderResponse(String orderId, String customerId, String customerName, String restaurantId,
                         String deliveryAddress, BigDecimal totalPrice, String status,
                         String transactionId, String driverId, String deliveredAt,
                         List<OrderItemEventDto> items) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.restaurantId = restaurantId;
        this.deliveryAddress = deliveryAddress;
        this.totalPrice = totalPrice;
        this.status = status;
        this.transactionId = transactionId;
        this.driverId = driverId;
        this.deliveredAt = deliveredAt;
        this.items = items;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getDriverId() {
        return driverId;
    }

    public String getDeliveredAt() {
        return deliveredAt;
    }

    public List<OrderItemEventDto> getItems() {
        return items;
    }
}
