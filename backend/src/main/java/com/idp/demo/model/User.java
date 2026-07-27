package com.idp.demo.model;

import java.util.List;

public class User {
    private String id;
    private String email;
    private String passwordHash;
    private List<String> roles;

    public User(String id, String email, String passwordHash, List<String> roles) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.roles = roles;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public List<String> getRoles() { return roles; }
}