package com.example.pro.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.pro.model.User;
import com.example.pro.model.Department;
import com.example.pro.repository.UserRepository;
import com.example.pro.repository.DepartmentRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public UserService(UserRepository userRepository,
                       DepartmentRepository departmentRepository) {

        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    // Add User
    public User addUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Department department = departmentRepository.findById(
                user.getDepartment().getDepartmentId()
        ).orElseThrow(() -> new RuntimeException("Department not found"));

        user.setDepartment(department);

        return userRepository.save(user);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get User By ID
    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    // Update User
    public User updateUser(Long id, User user) {

        User existingUser = getUserById(id);

        if (!existingUser.getEmail().equals(user.getEmail())
                && userRepository.existsByEmail(user.getEmail())) {

            throw new RuntimeException("Email already exists");
        }

        Department department = departmentRepository.findById(
                user.getDepartment().getDepartmentId()
        ).orElseThrow(() -> new RuntimeException("Department not found"));

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setPhone(user.getPhone());
        existingUser.setRole(user.getRole());
        existingUser.setDepartment(department);

        return userRepository.save(existingUser);
    }

    // Delete User
    public void deleteUser(Long id) {

        User user = getUserById(id);

        userRepository.delete(user);
    }

    // Get Users By Role
    public List<User> getUsersByRole(String role) {
        return userRepository.findByRole(role);
    }

    // Get Users By Department
    public List<User> getUsersByDepartment(Long departmentId) {

        if (!departmentRepository.existsById(departmentId)) {
            throw new RuntimeException("Department not found");
        }

        return userRepository.findByDepartment_DepartmentId(departmentId);
    }
}