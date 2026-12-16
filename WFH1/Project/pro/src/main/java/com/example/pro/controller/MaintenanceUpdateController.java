package com.example.pro.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.pro.model.MaintenanceUpdate;
import com.example.pro.service.MaintenanceUpdateService;

@RestController
@RequestMapping("/api/maintenance-updates")
public class MaintenanceUpdateController {

    private final MaintenanceUpdateService maintenanceUpdateService;

    public MaintenanceUpdateController(
            MaintenanceUpdateService maintenanceUpdateService) {

        this.maintenanceUpdateService = maintenanceUpdateService;
    }

    // Add maintenance update
    @PostMapping
    public MaintenanceUpdate addUpdate(@RequestBody MaintenanceUpdate update) {
        return maintenanceUpdateService.addUpdate(update);
    }

    // Get all maintenance updates
    @GetMapping
    public List<MaintenanceUpdate> getAllUpdates() {
        return maintenanceUpdateService.getAllUpdates();
    }

    // Get update by ID
    @GetMapping("/{id}")
    public MaintenanceUpdate getUpdateById(@PathVariable Long id) {
        return maintenanceUpdateService.getUpdateById(id);
    }

    // Get updates by request ID
    @GetMapping("/request/{requestId}")
    public List<MaintenanceUpdate> getUpdatesByRequest(
            @PathVariable Long requestId) {

        return maintenanceUpdateService.getUpdatesByRequest(requestId);
    }

    // Get updates by technician ID
    @GetMapping("/technician/{technicianId}")
    public List<MaintenanceUpdate> getUpdatesByTechnician(
            @PathVariable Long technicianId) {

        return maintenanceUpdateService.getUpdatesByTechnician(technicianId);
    }
}