package com.foodordering.restaurant.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    private String restaurantId;
    private String name;
    private String pickupAddress;

    private String taxId;
    private int kitchenStaffCount;

    public Restaurant() {
    }

    public Restaurant(String restaurantId, String name, String pickupAddress, String taxId, int kitchenStaffCount) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.pickupAddress = pickupAddress;
        this.taxId = taxId;
        this.kitchenStaffCount = kitchenStaffCount;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public int getKitchenStaffCount() {
        return kitchenStaffCount;
    }

    public void setKitchenStaffCount(int kitchenStaffCount) {
        this.kitchenStaffCount = kitchenStaffCount;
    }
}
