package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.Luggage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LuggageRepository extends JpaRepository<Luggage, Long> {
    Optional<Luggage> findByTagNoIgnoreCase(String tagNo);
    boolean existsByTagNoIgnoreCase(String tagNo);

    boolean existsByTagNo(String tagNo);
}
