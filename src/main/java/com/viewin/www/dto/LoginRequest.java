package com.viewin.www.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    // Email getter
    public String getEmail() {
        return email;
    }

    // Email setter
    public void setEmail(String email) {
        this.email = email;
    }

    // Password getter
    public String getPassword() {
        return password;
    }

    // Password setter
    public void setPassword(String password) {
        this.password = password;
    }
}