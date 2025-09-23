package com.example.mongodbproject.data;

import com.example.mongodbproject.entity.Category;
import com.example.mongodbproject.repository.CategoryRepository;
import com.example.mongodbproject.entity.ERole;
import com.example.mongodbproject.entity.Role;
import com.example.mongodbproject.entity.User;
import com.example.mongodbproject.repository.RoleRepository;
import com.example.mongodbproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepo;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final CategoryRepository catRepo;

    @Override
    public void run(String... args) {
        for (ERole r : ERole.values()) {
            roleRepo.findByName(r).orElseGet(() -> roleRepo.save(Role.builder().name(r).build()));
        }

        if (userRepo.findByUsername("admin").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .email("admin@local")
                    .password(encoder.encode("admin123"))
                    .roles(Set.of(
                            roleRepo.findByName(ERole.ROLE_ADMIN).orElseThrow(),
                            roleRepo.findByName(ERole.ROLE_USER).orElseThrow()))
                    .build();
            userRepo.save(admin);
        }

        if (userRepo.findByUsername("manager").isEmpty()) {
            User manager = User.builder()
                    .username("manager")
                    .email("manager@local")
                    .password(encoder.encode("manager123"))
                    .roles(Set.of(
                            roleRepo.findByName(ERole.ROLE_MANAGER).orElseThrow(),
                            roleRepo.findByName(ERole.ROLE_USER).orElseThrow()))
                    .build();
            userRepo.save(manager);
        }

        if (catRepo.count() == 0) {
            catRepo.save(Category.builder().name("Books").build());
            catRepo.save(Category.builder().name("Movies").build());
            catRepo.save(Category.builder().name("Music").build());
        }
    }
}