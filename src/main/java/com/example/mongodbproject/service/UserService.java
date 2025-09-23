package com.example.mongodbproject.service;

import com.example.mongodbproject.entity.ERole;
import com.example.mongodbproject.entity.Role;
import com.example.mongodbproject.entity.User;
import com.example.mongodbproject.repository.RoleRepository;
import com.example.mongodbproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;

    public List<User> findAll() { return users.findAll(); }

    public User createUser(String username, String email, String rawPassword, Set<ERole> roleNames) {
        Set<Role> roleSet = new HashSet<>();
        if (roleNames == null || roleNames.isEmpty()) {
            roleSet.add(roles.findByName(ERole.ROLE_USER).orElseThrow());
        } else {
            for (ERole rn : roleNames) {
                roleSet.add(roles.findByName(rn).orElseThrow());
            }
        }

        User u = User.builder()
                .username(username)
                .email(email)
                .password(encoder.encode(rawPassword))
                .roles(roleSet)
                .build();

        return users.save(u);
    }

    public void deleteById(String id) {
        users.deleteById(id);
    }

    public User addRole(String userId, String roleId) {
        User u = users.findById(userId).orElseThrow();
        Role r = roles.findById(roleId).orElseThrow();

        Set<Role> rs = u.getRoles();
        if (rs == null) rs = new HashSet<>();
        rs.add(r);
        u.setRoles(rs);

        return users.save(u);
    }

    public User removeRole(String userId, String roleId) {
        User u = users.findById(userId).orElseThrow();
        Role r = roles.findById(roleId).orElseThrow();

        Set<Role> rs = u.getRoles();
        if (rs != null) {
            rs.removeIf(x -> x != null && x.getId() != null && x.getId().equals(r.getId()));
            u.setRoles(rs);
        }
        return users.save(u);
    }
}
