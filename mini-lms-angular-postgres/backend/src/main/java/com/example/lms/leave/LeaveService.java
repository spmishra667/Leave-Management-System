package com.example.lms.leave;

import com.example.lms.common.BadRequestException;
import com.example.lms.common.NotFoundException;
import com.example.lms.employee.Employee;
import com.example.lms.employee.EmployeeRepository;
import com.example.lms.leave.dto.ApplyLeaveRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LeaveService {

    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository leaveRequestRepository;

    public LeaveService(EmployeeRepository employeeRepository, LeaveRequestRepository leaveRequestRepository) {
        this.employeeRepository = employeeRepository;
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public static int inclusiveDays(LocalDate start, LocalDate end) {
        return (int) ChronoUnit.DAYS.between(start, end) + 1;
    }

    @Transactional
    public LeaveRequest apply(ApplyLeaveRequest req) {
        Employee emp = employeeRepository.findById(req.employeeId)
                .orElseThrow(() -> new NotFoundException("Employee not found"));

        if (req.startDate.isAfter(req.endDate)) {
            throw new BadRequestException("Invalid dates: startDate must be on/before endDate");
        }
        if (req.startDate.isBefore(emp.getJoiningDate())) {
            throw new BadRequestException("Cannot apply for leave before joining date");
        }

        // Overlap check with PENDING or APPROVED leaves
        boolean overlap = leaveRequestRepository
                .existsByEmployeeAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        emp, List.of(LeaveStatus.PENDING, LeaveStatus.APPROVED),
                        req.endDate, req.startDate);
        if (overlap) {
            throw new BadRequestException("Overlapping leave request exists");
        }

        int days = inclusiveDays(req.startDate, req.endDate);
        if (days > emp.getLeaveBalance()) {
            throw new BadRequestException("Insufficient leave balance");
        }

        LeaveRequest lr = new LeaveRequest();
        lr.setEmployee(emp);
        lr.setStartDate(req.startDate);
        lr.setEndDate(req.endDate);
        lr.setDays(days);
        lr.setReason(req.reason);
        lr.setStatus(LeaveStatus.PENDING);

        return leaveRequestRepository.save(lr);
    }

    @Transactional
    public LeaveRequest approve(Long leaveId, String note) {
        LeaveRequest lr = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new NotFoundException("Leave request not found"));
        if (lr.getStatus() == LeaveStatus.APPROVED) return lr; // idempotent
        if (lr.getStatus() == LeaveStatus.REJECTED) {
            throw new BadRequestException("Cannot approve a rejected request");
        }

        Employee emp = lr.getEmployee();
        if (lr.getDays() > emp.getLeaveBalance()) {
            throw new BadRequestException("Insufficient balance to approve now");
        }
        emp.setLeaveBalance(emp.getLeaveBalance() - lr.getDays());

        lr.setStatus(LeaveStatus.APPROVED);
        lr.setApproverNote(note);
        lr.setDecisionAt(java.time.OffsetDateTime.now());

        // save order: employee then leaveRequest
        employeeRepository.save(emp);
        return leaveRequestRepository.save(lr);
    }

    @Transactional
    public LeaveRequest reject(Long leaveId, String note) {
        LeaveRequest lr = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new NotFoundException("Leave request not found"));
        if (lr.getStatus() == LeaveStatus.REJECTED) return lr; // idempotent
        if (lr.getStatus() == LeaveStatus.APPROVED) {
            throw new BadRequestException("Cannot reject an approved request");
        }
        lr.setStatus(LeaveStatus.REJECTED);
        lr.setApproverNote(note);
        lr.setDecisionAt(java.time.OffsetDateTime.now());
        return leaveRequestRepository.save(lr);
    }
}
