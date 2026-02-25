package com.example.learning_plateform.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}