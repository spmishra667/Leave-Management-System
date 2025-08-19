package com.example.lms.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class CreateEmployeeRequest {
    @NotBlank public String name;
    @NotBlank @Email public String email;
    @NotBlank public String department;
    @NotNull public LocalDate joiningDate;
}
