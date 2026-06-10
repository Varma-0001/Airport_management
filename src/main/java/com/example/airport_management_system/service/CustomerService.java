package com.example.airport_management_system.service;

import com.example.airport_management_system.dto.CustomerRequest;
import com.example.airport_management_system.dto.CustomerResponse;
import com.example.airport_management_system.entity.Customer;
import com.example.airport_management_system.exception.ResourceNotFoundException;
import com.example.airport_management_system.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse createCustomer(CustomerRequest request) {
        if (customerRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        if (customerRepository.existsByPassportNo(request.passportNo())) {
            throw new IllegalArgumentException("Passport number already exists");
        }

        Customer customer = Customer.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phone(request.phone())
                .passportNo(request.passportNo())
                .build();

        return mapToResponse(customerRepository.save(customer));
    }

    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public CustomerResponse getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));

        return mapToResponse(customer);
    }

    private CustomerResponse mapToResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getPassportNo(),
                customer.getCreatedAt()
        );
    }
}