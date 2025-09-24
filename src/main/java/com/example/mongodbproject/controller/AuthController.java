package com.example.mongodbproject.controller;

import com.example.mongodbproject.dto.*;
import com.example.mongodbproject.entity.*;
import com.example.mongodbproject.repository.*;
import com.example.mongodbproject.service.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        if (users.existsByUsername(req.username())) {
            return ResponseEntity.status(409).body(Map.of(
                    "error", "USERNAME_TAKEN",
                    "message", "Username already exists"
            ));
        }
        if (users.existsByEmail(req.email())) {
            return ResponseEntity.status(409).body(Map.of(
                    "error", "EMAIL_TAKEN",
                    "message", "Email already exists"
            ));
        }

        Role userRole = roles.findByName(ERole.ROLE_USER).orElseThrow();
        User u = User.builder()
                .username(req.username())
                .email(req.email())
                .password(encoder.encode(req.password()))
                .roles(Set.of(userRole))
                .build();
        users.save(u);

        return ResponseEntity.ok(Map.of(
                "message", "Registered"
        ));
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password())
        );

        UserDetails principal = (UserDetails) auth.getPrincipal();
        User entity = users.findByUsername(principal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", principal.getAuthorities().stream().map(Object::toString).toList());
        claims.put("uid", entity.getId());
        claims.put("email", entity.getEmail());

        String token = jwtService.generateToken(principal.getUsername(), claims);
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
