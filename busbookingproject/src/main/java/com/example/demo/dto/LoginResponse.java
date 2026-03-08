package com.example.demo.dto;

public class LoginResponse {
    private String status; // SUCCESS / INVALID
    private String role;   // ADMIN / USER
    private String email;

    public LoginResponse(String status, String role, String email) {
        this.status = status;
        this.role = role;
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }
}
