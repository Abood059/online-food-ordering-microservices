package com.foodordering.customer.config;

import com.foodordering.customer.model.Customer;
import com.foodordering.customer.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    public DataInitializer(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        if (customerRepository.count() == 0) {
            customerRepository.save(new Customer(
                    "cust-101",
                    "Abdulkhaliq Habib",
                    "+970-59-0000000",
                    "Gaza, Al-Rimal St.",
                    true,
                    "bcrypt$hidden_hash_101",
                    "visa-4111-hidden",
                    120,
                    "2025-05-10T10:00:00Z"
            ));
            customerRepository.save(new Customer(
                    "cust-102",
                    "Omar Hassan",
                    "+970-59-1111111",
                    "Gaza, Tal Al-Hawa",
                    false,
                    "bcrypt$hidden_hash_102",
                    "mc-5500-hidden",
                    15,
                    "2025-04-20T09:15:00Z"
            ));
        }
    }
}
