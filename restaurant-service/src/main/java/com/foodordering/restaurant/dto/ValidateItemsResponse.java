package com.foodordering.restaurant.dto;

import java.math.BigDecimal;
import java.util.List;

public class ValidateItemsResponse {
    private String restaurantId;
    private boolean allAvailable;
    private List<ValidatedItemDto> validatedItems;
    private BigDecimal totalAmount;

    public ValidateItemsResponse() {
    }

    public ValidateItemsResponse(String restaurantId, boolean allAvailable,
                                 List<ValidatedItemDto> validatedItems, BigDecimal totalAmount) {
        this.restaurantId = restaurantId;
        this.allAvailable = allAvailable;
        this.validatedItems = validatedItems;
        this.totalAmount = totalAmount;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public boolean isAllAvailable() {
        return allAvailable;
    }

    public void setAllAvailable(boolean allAvailable) {
        this.allAvailable = allAvailable;
    }

    public List<ValidatedItemDto> getValidatedItems() {
        return validatedItems;
    }

    public void setValidatedItems(List<ValidatedItemDto> validatedItems) {
        this.validatedItems = validatedItems;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
