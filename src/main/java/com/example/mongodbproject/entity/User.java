package com.example.mongodbproject.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Set;

@Getter @Setter
@Builder
@NoArgsConstructor @AllArgsConstructor
@Document(collection = "users")

public class User {
    @Id
    private String id;

    @Indexed(unique = true)
    private String username;
    @Indexed(unique = true)
    private String email;
    private String password;

    // nhúng role đơn giản
    private Set<Role> roles;
}
