package com.mmobile.pos.dto;

import com.mmobile.pos.config.UserRole;
import jakarta.validation.constraints.Email;

public class UserDto {
    @Email
    private String userEmail;
    private String password;
    private UserRole role;

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
