package com.foodordering.delivery.config;

import com.foodordering.delivery.model.Driver;
import com.foodordering.delivery.repository.DriverRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final DriverRepository driverRepository;

    public DataInitializer(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @Override
    public void run(String... args) {
        if (driverRepository.count() == 0) {
            driverRepository.save(new Driver(
                    "drv-14",
                    "Mohammed Salem",
                    true,
                    "LIC-GZ-7741",
                    new BigDecimal("2200.00")
            ));
            driverRepository.save(new Driver(
                    "drv-15",
                    "Ahmad Khaled",
                    true,
                    "LIC-GZ-8812",
                    new BigDecimal("2100.00")
            ));
        }
    }
}
