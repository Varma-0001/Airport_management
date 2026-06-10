package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByEmail(String email);
    boolean existsByPassportNo(String passportNo);
}
