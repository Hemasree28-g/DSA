
package com.example.pro.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.pro.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}