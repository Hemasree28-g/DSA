package com.example.pro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.pro.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByRole(String role);

    List<User> findByDepartment_DepartmentId(Long departmentId);

    boolean existsByEmail(String email);
}