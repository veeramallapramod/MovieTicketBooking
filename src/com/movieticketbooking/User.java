package com.movieticketbooking;

import java.io.Serializable;

public class User implements Serializable {

    public enum Role { ADMIN, CUSTOMER }

    private String username;
    private String password;
    private Role role;

    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }

    public boolean isAdmin() { return role == Role.ADMIN; }

    @Override
    public String toString() {
        return String.format("Username: %-15s | Role: %s", username, role);
    }
}