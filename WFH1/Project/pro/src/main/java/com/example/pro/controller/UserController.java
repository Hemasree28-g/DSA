package com.example.pro.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;

import com.example.pro.dto.UserRequestDTO;
import com.example.pro.dto.UserResponseDTO;
import com.example.pro.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Add user
    @PostMapping
    public ResponseEntity<UserResponseDTO> addUser(
            @Valid @RequestBody UserRequestDTO dto) {

        return new ResponseEntity<>(
                userService.addUser(dto),
                HttpStatus.CREATED);
    }

    // Get all users
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // Update user
    @PutMapping("/{id}")
    public UserResponseDTO updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDTO dto) {

        return userService.updateUser(id, dto);
    }

    // Delete user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }

    // Get users by role
    @GetMapping("/role/{role}")
    public List<UserResponseDTO> getUsersByRole(@PathVariable String role) {
        return userService.getUsersByRole(role);
    }

    // Get users by department
    @GetMapping("/department/{departmentId}")
    public List<UserResponseDTO> getUsersByDepartment(
            @PathVariable Long departmentId) {

        return userService.getUsersByDepartment(departmentId);
    }
}