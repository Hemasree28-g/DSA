
package com.example.pro.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.pro.model.Asset;
import com.example.pro.model.Department;
import com.example.pro.repository.AssetRepository;
import com.example.pro.repository.DepartmentRepository;

@Service
public class AssetService {

    private final AssetRepository assetRepository;
    private final DepartmentRepository departmentRepository;

    public AssetService(AssetRepository assetRepository,
                        DepartmentRepository departmentRepository) {

        this.assetRepository = assetRepository;
        this.departmentRepository = departmentRepository;
    }

    // Add Asset
    public Asset addAsset(Asset asset) {

        if (assetRepository.existsByAssetCode(asset.getAssetCode())) {
            throw new RuntimeException("Asset code already exists");
        }

        Department department = departmentRepository.findById(
                asset.getDepartment().getDepartmentId()
        ).orElseThrow(() -> new RuntimeException("Department not found"));

        asset.setDepartment(department);

        return assetRepository.save(asset);
    }

    // Get All Assets
    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    // Get Asset By ID
    public Asset getAssetById(Long id) {

        return assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found with ID: " + id));
    }

    // Update Asset
    public Asset updateAsset(Long id, Asset asset) {

        Asset existingAsset = getAssetById(id);

        if (!existingAsset.getAssetCode().equals(asset.getAssetCode())
                && assetRepository.existsByAssetCode(asset.getAssetCode())) {

            throw new RuntimeException("Asset code already exists");
        }

        Department department = departmentRepository.findById(
                asset.getDepartment().getDepartmentId()
        ).orElseThrow(() -> new RuntimeException("Department not found"));

        existingAsset.setAssetName(asset.getAssetName());
        existingAsset.setAssetCode(asset.getAssetCode());
        existingAsset.setAssetType(asset.getAssetType());
        existingAsset.setDepartment(department);
        existingAsset.setLocation(asset.getLocation());
        existingAsset.setPurchaseDate(asset.getPurchaseDate());
        existingAsset.setAssetStatus(asset.getAssetStatus());

        return assetRepository.save(existingAsset);
    }

    // Delete Asset
    public void deleteAsset(Long id) {

        Asset asset = getAssetById(id);

        assetRepository.delete(asset);
    }

    // Get Assets By Department
    public List<Asset> getAssetsByDepartment(Long departmentId) {

        if (!departmentRepository.existsById(departmentId)) {
            throw new RuntimeException("Department not found");
        }

        return assetRepository.findByDepartment_DepartmentId(departmentId);
    }

    // Get Assets By Type
    public List<Asset> getAssetsByType(String type) {
        return assetRepository.findByAssetType(type);
    }

    // Get Assets By Status
    public List<Asset> getAssetsByStatus(String status) {
        return assetRepository.findByAssetStatus(status);
    }
}