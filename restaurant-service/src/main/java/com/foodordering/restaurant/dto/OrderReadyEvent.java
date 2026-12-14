package com.foodordering.restaurant.dto;

public class OrderReadyEvent {
    private String eventId;
    private String eventType;
    private String orderId;
    private String restaurantId;
    private String pickupAddress;
    private String deliveryAddress;

    public OrderReadyEvent() {
    }

    public OrderReadyEvent(String eventId, String eventType, String orderId,
                           String restaurantId, String pickupAddress, String deliveryAddress) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.pickupAddress = pickupAddress;
        this.deliveryAddress = deliveryAddress;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
}
