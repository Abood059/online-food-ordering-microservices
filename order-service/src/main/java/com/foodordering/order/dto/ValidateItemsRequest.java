package com.foodordering.order.dto;

import java.util.List;

public class ValidateItemsRequest {
    private List<OrderItemRequest> items;

    public ValidateItemsRequest() {
    }

    public ValidateItemsRequest(List<OrderItemRequest> items) {
        this.items = items;
    }

    public List<OrderItemRequest> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }
}
