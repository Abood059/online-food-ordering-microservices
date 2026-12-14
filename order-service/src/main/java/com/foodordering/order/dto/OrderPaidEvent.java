package com.foodordering.order.dto;

public class OrderPaidEvent {
    private String eventId;
    private String eventType;
    private String timestamp;
    private OrderPaidPayload payload;

    public OrderPaidEvent() {
    }

    public OrderPaidEvent(String eventId, String eventType, String timestamp, OrderPaidPayload payload) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.timestamp = timestamp;
        this.payload = payload;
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

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public OrderPaidPayload getPayload() {
        return payload;
    }

    public void setPayload(OrderPaidPayload payload) {
        this.payload = payload;
    }
}
