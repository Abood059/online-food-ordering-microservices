package com.foodordering.customer.dto;

public class CustomerSummaryDto {
    private String customerId;
    private String fullName;
    private String phone;
    private String deliveryAddress;
    private boolean accountActive;

    public CustomerSummaryDto() {
    }

    public CustomerSummaryDto(String customerId, String fullName, String phone,
                              String deliveryAddress, boolean accountActive) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.phone = phone;
        this.deliveryAddress = deliveryAddress;
        this.accountActive = accountActive;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public boolean isAccountActive() {
        return accountActive;
    }

    public void setAccountActive(boolean accountActive) {
        this.accountActive = accountActive;
    }
}
