package org.example.session14.payload.request;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
