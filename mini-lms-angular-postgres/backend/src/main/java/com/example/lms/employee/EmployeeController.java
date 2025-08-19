package com.example.lms.employee;

import com.example.lms.common.NotFoundException;
import com.example.lms.employee.dto.CreateEmployeeRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @PostMapping
    public ResponseEntity<Employee> create(@Validated @RequestBody CreateEmployeeRequest req) {
        Employee e = new Employee(req.name, req.email, req.department, req.joiningDate);
        return ResponseEntity.ok(employeeRepository.save(e));
    }

    @GetMapping
    public List<Employee> list() {
        return employeeRepository.findAll();
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new NotFoundException("Employee not found"));
    }

    @GetMapping("/{id}/balance")
    public Map<String, Object> balance(@PathVariable Long id) {
        Employee e = employeeRepository.findById(id).orElseThrow(() -> new NotFoundException("Employee not found"));
        return Map.of("employeeId", e.getId(), "leaveBalance", e.getLeaveBalance());
    }
}
