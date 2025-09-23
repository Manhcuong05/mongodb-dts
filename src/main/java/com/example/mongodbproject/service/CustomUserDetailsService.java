package com.example.mongodbproject.service;

import com.example.mongodbproject.entity.User;
import com.example.mongodbproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository users;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = users.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(u.getUsername())
                .password(u.getPassword())
                .authorities(
                        u.getRoles() == null ?
                                java.util.List.of() :
                                u.getRoles().stream()
                                        .map(r -> new SimpleGrantedAuthority(r.getName().name()))
                                        .collect(Collectors.toList())
                )
                .build();
    }
}
