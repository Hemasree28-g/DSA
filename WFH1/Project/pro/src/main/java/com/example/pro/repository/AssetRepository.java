package com.example.pro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.pro.model.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByDepartment_DepartmentId(Long departmentId);

    List<Asset> findByAssetType(String assetType);

    List<Asset> findByAssetStatus(String assetStatus);

    boolean existsByAssetCode(String assetCode);
}