package com.authproject.jwtauth;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;
    private String password;
}
