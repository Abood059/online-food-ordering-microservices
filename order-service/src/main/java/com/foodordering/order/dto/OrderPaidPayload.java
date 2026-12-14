package com.foodordering.order.dto;

import java.util.List;

public class OrderPaidPayload {
    private String orderId;
    private String restaurantId;
    private String customerName;
    private String deliveryAddress;
    private List<OrderItemEventDto> items;

    public OrderPaidPayload() {
    }

    public OrderPaidPayload(String orderId, String restaurantId, String customerName,
                            String deliveryAddress, List<OrderItemEventDto> items) {
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        this.items = items;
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

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public List<OrderItemEventDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemEventDto> items) {
        this.items = items;
    }
}
