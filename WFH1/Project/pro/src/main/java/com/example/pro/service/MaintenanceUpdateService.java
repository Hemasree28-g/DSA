package com.example.pro.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.pro.model.MaintenanceUpdate;
import com.example.pro.model.ServiceRequest;
import com.example.pro.model.User;

import com.example.pro.repository.MaintenanceUpdateRepository;
import com.example.pro.repository.ServiceRequestRepository;
import com.example.pro.repository.UserRepository;

@Service
public class MaintenanceUpdateService {

    private final MaintenanceUpdateRepository maintenanceUpdateRepository;
    private final ServiceRequestRepository serviceRequestRepository;
    private final UserRepository userRepository;

    public MaintenanceUpdateService(
            MaintenanceUpdateRepository maintenanceUpdateRepository,
            ServiceRequestRepository serviceRequestRepository,
            UserRepository userRepository) {

        this.maintenanceUpdateRepository = maintenanceUpdateRepository;
        this.serviceRequestRepository = serviceRequestRepository;
        this.userRepository = userRepository;
    }

    // 1. Add maintenance update
    public MaintenanceUpdate addUpdate(MaintenanceUpdate update) {

        if (update.getServiceRequest() == null ||
                update.getServiceRequest().getRequestId() == null) {
            throw new RuntimeException("Request ID is required");
        }

        if (update.getTechnician() == null ||
                update.getTechnician().getUserId() == null) {
            throw new RuntimeException("Technician ID is required");
        }

        ServiceRequest request = serviceRequestRepository
                .findById(update.getServiceRequest().getRequestId())
                .orElseThrow(() -> new RuntimeException("Request not found"));

        User technician = userRepository
                .findById(update.getTechnician().getUserId())
                .orElseThrow(() -> new RuntimeException("Technician not found"));

        if (!"TECHNICIAN".equalsIgnoreCase(technician.getRole())) {
            throw new RuntimeException("Only technicians can add updates");
        }

        if (request.getTechnician() == null ||
                !request.getTechnician().getUserId().equals(technician.getUserId())) {
            throw new RuntimeException("This request is not assigned to you");
        }

        if ("CLOSED".equalsIgnoreCase(request.getStatus())) {
            throw new RuntimeException("Cannot update a closed request");
        }

        update.setServiceRequest(request);
        update.setTechnician(technician);
        update.setUpdatedAt(LocalDateTime.now());

        return maintenanceUpdateRepository.save(update);
    }

    // 2. Get all maintenance updates
    public List<MaintenanceUpdate> getAllUpdates() {
        return maintenanceUpdateRepository.findAll();
    }

    // 3. Get update by ID
    public MaintenanceUpdate getUpdateById(Long id) {
        return maintenanceUpdateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Update not found with ID: " + id));
    }

    // 4. Get updates by service request
    public List<MaintenanceUpdate> getUpdatesByRequest(Long requestId) {

        if (!serviceRequestRepository.existsById(requestId)) {
            throw new RuntimeException("Request not found");
        }

        return maintenanceUpdateRepository
                .findByServiceRequest_RequestId(requestId);
    }

    // 5. Get updates by technician
    public List<MaintenanceUpdate> getUpdatesByTechnician(Long technicianId) {

        User technician = userRepository.findById(technicianId)
                .orElseThrow(() -> new RuntimeException("Technician not found"));

        if (!"TECHNICIAN".equalsIgnoreCase(technician.getRole())) {
            throw new RuntimeException("User is not a technician");
        }

        return maintenanceUpdateRepository
                .findByTechnician_UserId(technicianId);
    }
}