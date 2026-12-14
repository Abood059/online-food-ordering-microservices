package com.foodordering.delivery.dto;

public class OrderDeliveredEvent {
    private String eventId;
    private String eventType;
    private String orderId;
    private String driverId;
    private String deliveredAt;

    public OrderDeliveredEvent() {
    }

    public OrderDeliveredEvent(String eventId, String eventType, String orderId,
                               String driverId, String deliveredAt) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.orderId = orderId;
        this.driverId = driverId;
        this.deliveredAt = deliveredAt;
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

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(String deliveredAt) {
        this.deliveredAt = deliveredAt;
    }
}
