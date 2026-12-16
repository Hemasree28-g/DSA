package com.example.pro.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.pro.model.Department;
import com.example.pro.repository.DepartmentRepository;
import com.example.pro.repository.AssetRepository;
import com.example.pro.repository.UserRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final AssetRepository assetRepository;
    private final UserRepository userRepository;

    public DepartmentService(DepartmentRepository departmentRepository,
                             AssetRepository assetRepository,
                             UserRepository userRepository) {

        this.departmentRepository = departmentRepository;
        this.assetRepository = assetRepository;
        this.userRepository = userRepository;
    }

    // Add Department
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Get All Departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get Department By ID
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with ID: " + id));
    }

    // Update Department
    public Department updateDepartment(Long id, Department department) {

        Department existingDepartment = getDepartmentById(id);

        existingDepartment.setDepartmentName(department.getDepartmentName());
        existingDepartment.setBuilding(department.getBuilding());
        existingDepartment.setFloor(department.getFloor());

        return departmentRepository.save(existingDepartment);
    }

    // Delete Department
    public void deleteDepartment(Long id) {

        Department department = getDepartmentById(id);

        if (assetRepository.existsByDepartment_DepartmentId(id)) {
            throw new RuntimeException("Cannot delete department because assets exist");
        }

        if (userRepository.existsByDepartment_DepartmentId(id)) {
            throw new RuntimeException("Cannot delete department because users exist");
        }

        departmentRepository.delete(department);
    }
}