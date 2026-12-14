package com.foodordering.delivery.dto;

public class DriverSummaryDto {
    private String driverId;
    private String name;
    private boolean available;

    public DriverSummaryDto(String driverId, String name, boolean available) {
        this.driverId = driverId;
        this.name = name;
        this.available = available;
    }

    public String getDriverId() {
        return driverId;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }
}
