package com.example.lms.leave.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ApplyLeaveRequest {
    @NotNull public Long employeeId;
    @NotNull public LocalDate startDate;
    @NotNull public LocalDate endDate;
    public String reason;
}
