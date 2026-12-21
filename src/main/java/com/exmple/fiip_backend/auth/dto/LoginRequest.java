package com.exmple.fiip_backend.auth.dto;

public class LoginRequest {
    private final String email;
    private final String pw;

    public LoginRequest(String email, String pw) {
        this.email = email;
        this.pw = pw;
    }

    public String getEmail() {
        return email;
    }

    public String getPw() {
        return pw;
    }
}