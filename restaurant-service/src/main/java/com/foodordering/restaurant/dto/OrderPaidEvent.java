package com.foodordering.restaurant.dto;

public class OrderPaidEvent {
    private String eventId;
    private String eventType;
    private String timestamp;
    private OrderPaidPayload payload;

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
