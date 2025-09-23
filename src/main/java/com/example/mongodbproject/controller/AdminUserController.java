package com.example.mongodbproject.controller;

import com.example.mongodbproject.entity.ERole;
import com.example.mongodbproject.entity.User;
import com.example.mongodbproject.service.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public List<User> all() {
        return userService.findAll();
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody CreateUserRequest req) {
        User u = userService.createUser(
                req.getUsername(), req.getEmail(), req.getPassword(), req.getRoles()
        );
        return ResponseEntity.ok(u);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<User> addRole(@PathVariable String userId, @PathVariable String roleId) {
        return ResponseEntity.ok(userService.addRole(userId, roleId));
    }

    @DeleteMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<User> removeRole(@PathVariable String userId, @PathVariable String roleId) {
        return ResponseEntity.ok(userService.removeRole(userId, roleId));
    }

    @Data
    public static class CreateUserRequest {
        private String username;
        private String email;
        private String password;
        private Set<ERole> roles;
    }
}
