package com.foodordering.restaurant.dto;

import java.util.List;

public class ValidateItemsRequest {
    private List<ItemQuantityDto> items;

    public List<ItemQuantityDto> getItems() {
        return items;
    }

    public void setItems(List<ItemQuantityDto> items) {
        this.items = items;
    }
}
