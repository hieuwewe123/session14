package org.example.session14.controller;

import jakarta.validation.Valid;
import org.example.session14.dto.EmployeeCreateDTO;
import org.example.session14.dto.EmployeeUpdateDTO;
import org.example.session14.entity.Employee;
import org.example.session14.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // API tạo mới (đã có)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Employee> createEmployee(
            @Valid @ModelAttribute EmployeeCreateDTO dto) throws IOException {

        Employee saved = employeeService.createEmployee(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // API cập nhật
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @ModelAttribute EmployeeUpdateDTO dto) throws IOException {

        Employee updated = employeeService.updateEmployee(id, dto);
        return ResponseEntity.ok(updated);
    }
}