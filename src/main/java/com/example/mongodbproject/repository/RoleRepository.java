package com.example.mongodbproject.repository;

import com.example.mongodbproject.entity.ERole;
import com.example.mongodbproject.entity.Role;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RoleRepository extends MongoRepository<Role, String> {
    Optional<Role> findByName(ERole name);
}
