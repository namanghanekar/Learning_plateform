package com.example.learning_plateform.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;

    // Must match Role enum values: ADMIN, INSTRUCTOR, STUDENT
    private String role;
}