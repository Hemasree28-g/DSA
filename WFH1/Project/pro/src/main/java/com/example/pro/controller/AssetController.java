package com.example.pro.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.pro.model.Asset;
import com.example.pro.service.AssetService;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    // Add asset
    @PostMapping
    public Asset addAsset(@RequestBody Asset asset) {
        return assetService.addAsset(asset);
    }

    // Get all assets
    @GetMapping
    public List<Asset> getAllAssets() {
        return assetService.getAllAssets();
    }

    // Get asset by ID
    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id);
    }

    // Update asset
    @PutMapping("/{id}")
    public Asset updateAsset(
            @PathVariable Long id,
            @RequestBody Asset asset) {

        return assetService.updateAsset(id, asset);
    }

    // Delete asset
    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {

        assetService.deleteAsset(id);

        return "Asset deleted successfully";
    }

    // Get assets by department
    @GetMapping("/department/{departmentId}")
    public List<Asset> getAssetsByDepartment(
            @PathVariable Long departmentId) {

        return assetService.getAssetsByDepartment(departmentId);
    }

    // Get assets by type
    @GetMapping("/type/{type}")
    public List<Asset> getAssetsByType(@PathVariable String type) {
        return assetService.getAssetsByType(type);
    }

    // Get assets by status
    @GetMapping("/status/{status}")
    public List<Asset> getAssetsByStatus(@PathVariable String status) {
        return assetService.getAssetsByStatus(status);
    }
}