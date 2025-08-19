package com.example.lms.leave;

import com.example.lms.common.BadRequestException;
import com.example.lms.employee.Employee;
import com.example.lms.employee.EmployeeRepository;
import com.example.lms.leave.dto.ApplyLeaveRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LeaveServiceTest {

    private EmployeeRepository employeeRepository;
    private LeaveRequestRepository leaveRequestRepository;
    private LeaveService leaveService;

    @BeforeEach
    void setup() {
        employeeRepository = Mockito.mock(EmployeeRepository.class);
        leaveRequestRepository = Mockito.mock(LeaveRequestRepository.class);
        leaveService = new LeaveService(employeeRepository, leaveRequestRepository);
    }

    @Test
    void rejectsInvalidDates() {
        Employee e = new Employee("A", "a@b.com", "Eng", LocalDate.of(2024,1,1));
        e.setId(1L);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e));

        ApplyLeaveRequest req = new ApplyLeaveRequest();
        req.employeeId = 1L;
        req.startDate = LocalDate.of(2024,2,10);
        req.endDate = LocalDate.of(2024,2,5);

        assertThrows(BadRequestException.class, () -> leaveService.apply(req));
    }

    @Test
    void rejectsBeforeJoining() {
        Employee e = new Employee("A", "a@b.com", "Eng", LocalDate.of(2024,2,10));
        e.setId(1L);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e));

        ApplyLeaveRequest req = new ApplyLeaveRequest();
        req.employeeId = 1L;
        req.startDate = LocalDate.of(2024,2,9);
        req.endDate = LocalDate.of(2024,2,12);

        assertThrows(BadRequestException.class, () -> leaveService.apply(req));
    }

    @Test
    void rejectsOverlap() {
        Employee e = new Employee("A", "a@b.com", "Eng", LocalDate.of(2024,1,1));
        e.setId(1L);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(leaveRequestRepository.existsByEmployeeAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                any(), any(), any(), any())).thenReturn(true);

        ApplyLeaveRequest req = new ApplyLeaveRequest();
        req.employeeId = 1L;
        req.startDate = LocalDate.of(2024,2,10);
        req.endDate = LocalDate.of(2024,2,12);

        assertThrows(BadRequestException.class, () -> leaveService.apply(req));
    }

    @Test
    void rejectsInsufficientBalance() {
        Employee e = new Employee("A", "a@b.com", "Eng", LocalDate.of(2024,1,1));
        e.setId(1L);
        e.setLeaveBalance(1);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(leaveRequestRepository.existsByEmployeeAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                any(), any(), any(), any())).thenReturn(false);

        ApplyLeaveRequest req = new ApplyLeaveRequest();
        req.employeeId = 1L;
        req.startDate = LocalDate.of(2024,2,10);
        req.endDate = LocalDate.of(2024,2,12);

        assertThrows(BadRequestException.class, () -> leaveService.apply(req));
    }
}
