package com.foodordering.restaurant.dto;

import java.math.BigDecimal;

public class ValidatedItemDto {
    private String menuItemId;
    private String name;
    private BigDecimal unitPrice;
    private boolean available;

    public ValidatedItemDto() {
    }

    public ValidatedItemDto(String menuItemId, String name, BigDecimal unitPrice, boolean available) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.available = available;
    }

    public String getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(String menuItemId) {
        this.menuItemId = menuItemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
