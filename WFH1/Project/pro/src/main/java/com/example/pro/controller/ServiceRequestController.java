package com.example.pro.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.pro.model.ServiceRequest;
import com.example.pro.service.ServiceRequestService;

@RestController
@RequestMapping("/api/requests")
public class ServiceRequestController {

    private final ServiceRequestService serviceRequestService;

    public ServiceRequestController(ServiceRequestService serviceRequestService) {
        this.serviceRequestService = serviceRequestService;
    }

    // Create service request
    @PostMapping
    public ServiceRequest createRequest(@RequestBody ServiceRequest request) {
        return serviceRequestService.createRequest(request);
    }

    // Get all requests
    @GetMapping
    public List<ServiceRequest> getAllRequests() {
        return serviceRequestService.getAllRequests();
    }

    // Get request by ID
    @GetMapping("/{id}")
    public ServiceRequest getRequestById(@PathVariable Long id) {
        return serviceRequestService.getRequestById(id);
    }

    // Update request details
    @PutMapping("/{id}")
    public ServiceRequest updateRequest(
            @PathVariable Long id,
            @RequestBody ServiceRequest request) {

        return serviceRequestService.updateRequest(id, request);
    }

    // Assign technician
    @PutMapping("/{requestId}/assign/{technicianId}")
    public ServiceRequest assignTechnician(
            @PathVariable Long requestId,
            @PathVariable Long technicianId) {

        return serviceRequestService.assignTechnician(requestId, technicianId);
    }

    // Update request status
    @PutMapping("/{requestId}/status")
    public ServiceRequest updateStatus(
            @PathVariable Long requestId,
            @RequestParam String newStatus,
            @RequestParam Long technicianId) {

        return serviceRequestService.updateStatus(
                requestId, newStatus, technicianId);
    }

    // Get requests by user
    @GetMapping("/user/{userId}")
    public List<ServiceRequest> getRequestsByUser(@PathVariable Long userId) {
        return serviceRequestService.getRequestsByUser(userId);
    }

    // Get requests by status
    @GetMapping("/status/{status}")
    public List<ServiceRequest> getRequestsByStatus(@PathVariable String status) {
        return serviceRequestService.getRequestsByStatus(status);
    }

    // Get requests by priority
    @GetMapping("/priority/{priority}")
    public List<ServiceRequest> getRequestsByPriority(@PathVariable String priority) {
        return serviceRequestService.getRequestsByPriority(priority);
    }

    // Get requests by technician
    @GetMapping("/technician/{technicianId}")
    public List<ServiceRequest> getRequestsByTechnician(
            @PathVariable Long technicianId) {

        return serviceRequestService.getRequestsByTechnician(technicianId);
    }
}