package com.idp.demo.repository;

import com.idp.demo.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final List<User> users;

    public UserRepository(PasswordEncoder passwordEncoder) {
        String defaultHash = passwordEncoder.encode("Password123!");

        this.users = Arrays.asList(
            new User("user_admin", "admin@company.com", defaultHash, Arrays.asList("admin", "developer")),
            new User("user_dev", "dev@company.com", defaultHash, List.of("developer"))
        );
    }

    public Optional<User> findByEmail(String email) {
        return users.stream().filter(u -> u.getEmail().equalsIgnoreCase(email)).findFirst();
    }

    public Optional<User> findById(String id) {
        return users.stream().filter(u -> u.getId().equalsIgnoreCase(id)).findFirst();
    }
}