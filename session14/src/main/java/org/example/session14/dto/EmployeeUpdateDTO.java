package org.example.session14.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public record EmployeeUpdateDTO(

        @NotBlank(message = "Họ và tên không được để trống")
        @Size(min = 5, message = "Họ và tên phải có ít nhất 5 ký tự")
        String fullName,

        @NotBlank(message = "Email không được để trống")
        @Email(message = "Email không đúng định dạng")
        String email,

        // Không bắt buộc thay đổi department nếu không gửi
        String department,

        // Ảnh đại diện: hoàn toàn optional (có thể null)
        MultipartFile avatarFile
) {}