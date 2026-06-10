package com.example.airport_management_system.repository;

import com.example.airport_management_system.entity.LostItemReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LostItemReportRepository extends JpaRepository<LostItemReport, Long> {
    List<LostItemReport> findByUserIdOrderByCreatedAtDesc(Long userId);
}
