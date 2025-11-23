package com.healthcare.user_service.controller;

import com.healthcare.user_service.entity.User;
import com.healthcare.user_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping
    public List<User> getAllUser() {
        return service.getAllUser();
    }

    @GetMapping("/{username}")
    public Optional<User> getUserByUsername(@PathVariable String username) {
        return service.getUserByUsername(username);
    }

    @DeleteMapping("/{id}")
    public String deleteUserName(@PathVariable Long id) {
        return service.deleteUser(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        Optional<User> optionalUser = service.getUserById(id);
        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found with id: " + id);
        }

        User existing = optionalUser.get();
        existing.setPassword(userDetails.getPassword());
        existing.setRole(userDetails.getRole());
        return service.updateUser(existing);
    }
}
