package com.foodordering.restaurant.service;

import com.foodordering.restaurant.dto.*;
import com.foodordering.restaurant.messaging.RestaurantEventPublisher;
import com.foodordering.restaurant.model.KitchenOrder;
import com.foodordering.restaurant.model.MenuItem;
import com.foodordering.restaurant.model.Restaurant;
import com.foodordering.restaurant.repository.KitchenOrderRepository;
import com.foodordering.restaurant.repository.MenuItemRepository;
import com.foodordering.restaurant.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;
    private final KitchenOrderRepository kitchenOrderRepository;
    private final RestaurantEventPublisher eventPublisher;

    public RestaurantService(RestaurantRepository restaurantRepository,
                             MenuItemRepository menuItemRepository,
                             KitchenOrderRepository kitchenOrderRepository,
                             RestaurantEventPublisher eventPublisher) {
        this.restaurantRepository = restaurantRepository;
        this.menuItemRepository = menuItemRepository;
        this.kitchenOrderRepository = kitchenOrderRepository;
        this.eventPublisher = eventPublisher;
    }

    public ValidateItemsResponse validateItems(String restaurantId, ValidateItemsRequest request) {
        List<ValidatedItemDto> validatedItems = new ArrayList<>();
        boolean allAvailable = restaurantRepository.existsById(restaurantId);
        BigDecimal totalAmount = BigDecimal.ZERO;

        if (request.getItems() != null) {
            for (ItemQuantityDto itemReq : request.getItems()) {
                Optional<MenuItem> found = menuItemRepository.findByMenuItemIdAndRestaurantId(
                        itemReq.getMenuItemId(), restaurantId);

                if (found.isPresent()) {
                    MenuItem menuItem = found.get();
                    boolean itemAvailable = menuItem.isAvailable() && itemReq.getQuantity() > 0;
                    if (!itemAvailable) {
                        allAvailable = false;
                    } else {
                        totalAmount = totalAmount.add(
                                menuItem.getUnitPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()))
                        );
                    }
                    validatedItems.add(new ValidatedItemDto(
                            menuItem.getMenuItemId(),
                            menuItem.getName(),
                            menuItem.getUnitPrice(),
                            itemAvailable
                    ));
                } else {
                    allAvailable = false;
                    validatedItems.add(new ValidatedItemDto(
                            itemReq.getMenuItemId(),
                            "Unknown Item",
                            BigDecimal.ZERO,
                            false
                    ));
                }
            }
        } else {
            allAvailable = false;
        }

        return new ValidateItemsResponse(restaurantId, allAvailable, validatedItems, totalAmount);
    }

    public void acceptPaidOrder(OrderPaidEvent event) {
        if (event == null || event.getPayload() == null) {
            return;
        }
        OrderPaidPayload payload = event.getPayload();
        String summary = payload.getItems() == null ? "" :
                payload.getItems().stream()
                        .map(i -> i.getName() + " x" + i.getQuantity())
                        .collect(Collectors.joining(", "));

        KitchenOrder kitchenOrder = new KitchenOrder(
                payload.getOrderId(),
                payload.getRestaurantId(),
                payload.getCustomerName(),
                payload.getDeliveryAddress(),
                summary,
                "PREPARING"
        );
        kitchenOrderRepository.save(kitchenOrder);
    }

    public Optional<KitchenOrder> markOrderReady(String orderId) {
        Optional<KitchenOrder> optionalOrder = kitchenOrderRepository.findById(orderId);
        if (optionalOrder.isEmpty()) {
            return Optional.empty();
        }

        KitchenOrder kitchenOrder = optionalOrder.get();
        kitchenOrder.setStatus("READY");
        kitchenOrderRepository.save(kitchenOrder);

        String pickupAddress = restaurantRepository.findById(kitchenOrder.getRestaurantId())
                .map(Restaurant::getPickupAddress)
                .orElse("Unknown Restaurant Address");

        OrderReadyEvent readyEvent = new OrderReadyEvent(
                "evt-" + UUID.randomUUID().toString().substring(0, 8),
                "OrderReadyEvent",
                kitchenOrder.getOrderId(),
                kitchenOrder.getRestaurantId(),
                pickupAddress,
                kitchenOrder.getDeliveryAddress()
        );
        eventPublisher.publishOrderReady(readyEvent);
        return Optional.of(kitchenOrder);
    }

    public List<MenuItem> getMenuByRestaurant(String restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    public List<KitchenOrder> getAllKitchenOrders() {
        return kitchenOrderRepository.findAll();
    }
}
