package com.example.pro.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.pro.model.Asset;
import com.example.pro.model.ServiceRequest;
import com.example.pro.model.User;

import com.example.pro.repository.AssetRepository;
import com.example.pro.repository.ServiceRequestRepository;
import com.example.pro.repository.UserRepository;

@Service
public class ServiceRequestService {

    private final ServiceRequestRepository serviceRequestRepository;
    private final UserRepository userRepository;
    private final AssetRepository assetRepository;

    public ServiceRequestService(
            ServiceRequestRepository serviceRequestRepository,
            UserRepository userRepository,
            AssetRepository assetRepository) {

        this.serviceRequestRepository = serviceRequestRepository;
        this.userRepository = userRepository;
        this.assetRepository = assetRepository;
    }

    // 1. Create a service request
    public ServiceRequest createRequest(ServiceRequest request) {

        if (request.getUser() == null || request.getUser().getUserId() == null) {
            throw new RuntimeException("User ID is required");
        }

        if (request.getAsset() == null || request.getAsset().getAssetId() == null) {
            throw new RuntimeException("Asset ID is required");
        }

        User user = userRepository.findById(request.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Asset asset = assetRepository.findById(request.getAsset().getAssetId())
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        if (!"ACTIVE".equalsIgnoreCase(asset.getAssetStatus())) {
            throw new RuntimeException("Cannot create request for an inactive asset");
        }

        request.setUser(user);
        request.setAsset(asset);
        request.setTechnician(null);
        request.setStatus("OPEN");
        request.setCreatedAt(LocalDateTime.now());
        request.setResolvedAt(null);

        return serviceRequestRepository.save(request);
    }

    // 2. Get all service requests
    public List<ServiceRequest> getAllRequests() {
        return serviceRequestRepository.findAll();
    }

    // 3. Get request by ID
    public ServiceRequest getRequestById(Long id) {
        return serviceRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with ID: " + id));
    }

    // 4. Update request details
    public ServiceRequest updateRequest(Long id, ServiceRequest request) {

        ServiceRequest existingRequest = getRequestById(id);

        existingRequest.setTitle(request.getTitle());
        existingRequest.setDescription(request.getDescription());
        existingRequest.setPriority(request.getPriority());

        return serviceRequestRepository.save(existingRequest);
    }

    // 5. Assign technician
    public ServiceRequest assignTechnician(Long requestId, Long technicianId) {

        ServiceRequest request = getRequestById(requestId);

        User technician = userRepository.findById(technicianId)
                .orElseThrow(() -> new RuntimeException("Technician not found"));

        if (!"TECHNICIAN".equalsIgnoreCase(technician.getRole())) {
            throw new RuntimeException("Selected user is not a technician");
        }

        if (!"OPEN".equalsIgnoreCase(request.getStatus())) {
            throw new RuntimeException("Only OPEN requests can be assigned");
        }

        request.setTechnician(technician);
        request.setStatus("ASSIGNED");

        return serviceRequestRepository.save(request);
    }

    // 6. Update request status
    public ServiceRequest updateStatus(Long requestId, String newStatus, Long technicianId) {

        ServiceRequest request = getRequestById(requestId);

        User technician = userRepository.findById(technicianId)
                .orElseThrow(() -> new RuntimeException("Technician not found"));

        if (!"TECHNICIAN".equalsIgnoreCase(technician.getRole())) {
            throw new RuntimeException("Only technicians can update request status");
        }

        if (request.getTechnician() == null ||
                !request.getTechnician().getUserId().equals(technicianId)) {
            throw new RuntimeException("This request is not assigned to you");
        }

        String currentStatus = request.getStatus();

        boolean validTransition =
                ("ASSIGNED".equals(currentStatus) && "IN_PROGRESS".equals(newStatus)) ||
                ("IN_PROGRESS".equals(currentStatus) && "RESOLVED".equals(newStatus));

        if (!validTransition) {
            throw new RuntimeException("Invalid status transition");
        }

        if ("RESOLVED".equals(newStatus)) {
            request.setResolvedAt(LocalDateTime.now());
        }

        request.setStatus(newStatus);

        return serviceRequestRepository.save(request);
    }

    // 7. Get requests by user
    public List<ServiceRequest> getRequestsByUser(Long userId) {
        return serviceRequestRepository.findByUser_UserId(userId);
    }

    // 8. Get requests by status
    public List<ServiceRequest> getRequestsByStatus(String status) {
        return serviceRequestRepository.findByStatus(status);
    }

    // 9. Get requests by priority
    public List<ServiceRequest> getRequestsByPriority(String priority) {
        return serviceRequestRepository.findByPriority(priority);
    }

    // 10. Get requests assigned to a technician
    public List<ServiceRequest> getRequestsByTechnician(Long technicianId) {
        return serviceRequestRepository.findByTechnician_UserId(technicianId);
    }
}