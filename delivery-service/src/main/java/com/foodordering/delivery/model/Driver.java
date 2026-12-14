package com.foodordering.delivery.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    private String driverId;
    private String name;
    private boolean available;

    private String licenseInfo;
    private BigDecimal salary;

    public Driver() {
    }

    public Driver(String driverId, String name, boolean available, String licenseInfo, BigDecimal salary) {
        this.driverId = driverId;
        this.name = name;
        this.available = available;
        this.licenseInfo = licenseInfo;
        this.salary = salary;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getLicenseInfo() {
        return licenseInfo;
    }

    public void setLicenseInfo(String licenseInfo) {
        this.licenseInfo = licenseInfo;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
}
