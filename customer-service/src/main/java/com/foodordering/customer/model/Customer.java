package com.foodordering.customer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    private String customerId;
    private String fullName;
    private String phone;
    private String deliveryAddress;
    private boolean accountActive;

    private String passwordHash;
    private String savedCardRef;
    private int loyaltyPoints;
    private String lastLoginLog;

    public Customer() {
    }

    public Customer(String customerId, String fullName, String phone, String deliveryAddress,
                    boolean accountActive, String passwordHash, String savedCardRef,
                    int loyaltyPoints, String lastLoginLog) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.phone = phone;
        this.deliveryAddress = deliveryAddress;
        this.accountActive = accountActive;
        this.passwordHash = passwordHash;
        this.savedCardRef = savedCardRef;
        this.loyaltyPoints = loyaltyPoints;
        this.lastLoginLog = lastLoginLog;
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

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getSavedCardRef() {
        return savedCardRef;
    }

    public void setSavedCardRef(String savedCardRef) {
        this.savedCardRef = savedCardRef;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public String getLastLoginLog() {
        return lastLoginLog;
    }

    public void setLastLoginLog(String lastLoginLog) {
        this.lastLoginLog = lastLoginLog;
    }
}
