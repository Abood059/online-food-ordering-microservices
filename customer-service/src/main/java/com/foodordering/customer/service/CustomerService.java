package com.foodordering.customer.service;

import com.foodordering.customer.dto.CreateCustomerRequest;
import com.foodordering.customer.dto.CustomerSummaryDto;
import com.foodordering.customer.model.Customer;
import com.foodordering.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Optional<CustomerSummaryDto> getCustomerSummary(String customerId) {
        return customerRepository.findById(customerId).map(this::toSummaryDto);
    }

    public List<CustomerSummaryDto> getAllCustomers() {
        return customerRepository.findAll().stream().map(this::toSummaryDto).toList();
    }

    public CustomerSummaryDto createCustomer(CreateCustomerRequest request) {
        String id = request.getCustomerId() != null && !request.getCustomerId().isBlank()
                ? request.getCustomerId()
                : "cust-" + UUID.randomUUID().toString().substring(0, 6);

        Customer customer = new Customer(
                id,
                request.getFullName(),
                request.getPhone(),
                request.getDeliveryAddress(),
                true,
                "hashed-" + (request.getPassword() != null ? request.getPassword().hashCode() : 0),
                "card-none",
                0,
                "created-now"
        );
        Customer saved = customerRepository.save(customer);
        return toSummaryDto(saved);
    }

    private CustomerSummaryDto toSummaryDto(Customer customer) {
        return new CustomerSummaryDto(
                customer.getCustomerId(),
                customer.getFullName(),
                customer.getPhone(),
                customer.getDeliveryAddress(),
                customer.isAccountActive()
        );
    }
}
