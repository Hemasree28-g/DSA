package com.example.pro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.pro.model.MaintenanceUpdate;

public interface MaintenanceUpdateRepository extends JpaRepository<MaintenanceUpdate, Long> {

    List<MaintenanceUpdate> findByServiceRequest_RequestId(Long requestId);

    List<MaintenanceUpdate> findByTechnician_UserId(Long technicianId);
}