package org.example.session14.dto;

import org.springframework.web.multipart.MultipartFile;

public record EmployeeCreateDTO(
        String fullName,
        String email,
        String department,
        MultipartFile avatarFile
) {}