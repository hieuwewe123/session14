package org.example.session14.dto;

import lombok.Data;

@Data
public class ActivateRequest {
    private String email;
    private String otp;
}