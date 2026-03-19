package org.example.session14.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.example.session14.dto.EmployeeCreateDTO;
import org.example.session14.dto.EmployeeUpdateDTO;
import org.example.session14.entity.Employee;
import org.example.session14.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private Cloudinary cloudinary;

    public Employee createEmployee(EmployeeCreateDTO dto) throws IOException {
        String avatarUrl = null;

        if (dto.avatarFile() != null && !dto.avatarFile().isEmpty()) {
            Map uploadResult = cloudinary.uploader().upload(
                    dto.avatarFile().getBytes(),
                    ObjectUtils.asMap(
                            "folder", "employees/avatars",
                            "resource_type", "image"
                    )
            );
            avatarUrl = (String) uploadResult.get("secure_url");
        }

        Employee employee = new Employee();
        employee.setFullName(dto.fullName());
        employee.setEmail(dto.email());
        employee.setDepartment(dto.department());
        employee.setAvatarUrl(avatarUrl);

        return employeeRepository.save(employee);
    }

    // Phương thức cập nhật
    public Employee updateEmployee(Long id, EmployeeUpdateDTO dto) throws IOException {

        // Tìm nhân viên theo ID
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy nhân viên với ID: " + id);
        }

        Employee employee = optionalEmployee.get();

        // Cập nhật các trường text (luôn cập nhật nếu gửi lên)
        if (dto.fullName() != null) {
            employee.setFullName(dto.fullName());
        }
        if (dto.email() != null) {
            employee.setEmail(dto.email());
        }
        if (dto.department() != null) {
            employee.setDepartment(dto.department());
        }

        // Xử lý ảnh: nếu có file mới → upload và cập nhật URL
        MultipartFile avatarFile = dto.avatarFile();
        if (avatarFile != null && !avatarFile.isEmpty()) {
            try {
                Map uploadResult = cloudinary.uploader().upload(
                        avatarFile.getBytes(),
                        ObjectUtils.asMap(
                                "folder", "employees/avatars",
                                "resource_type", "image",
                                "overwrite", true  // ghi đè nếu cần
                        )
                );
                String newAvatarUrl = (String) uploadResult.get("secure_url");
                employee.setAvatarUrl(newAvatarUrl);
            } catch (IOException e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Lỗi upload ảnh: " + e.getMessage());
            }
        }
        // Nếu không gửi avatarFile → giữ nguyên avatarUrl cũ (không làm gì)

        // Lưu lại
        return employeeRepository.save(employee);
    }
}