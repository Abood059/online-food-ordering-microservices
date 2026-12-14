package com.foodordering.delivery.repository;

import com.foodordering.delivery.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver, String> {
    Optional<Driver> findFirstByAvailableTrue();
}
