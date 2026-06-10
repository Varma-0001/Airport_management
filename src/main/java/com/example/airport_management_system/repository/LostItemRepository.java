package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.LostItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LostItemRepository extends JpaRepository<LostItem, Long> {
    List<LostItem> findByItemNameContainingIgnoreCaseOrFoundLocationContainingIgnoreCase(
            String itemName,
            String foundLocation
    );
}
