package com.example.pro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.pro.model.ServiceRequest;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByUser_UserId(Long userId);

    List<ServiceRequest> findByStatus(String status);

    List<ServiceRequest> findByPriority(String priority);

    List<ServiceRequest> findByTechnician_UserId(Long technicianId);
}