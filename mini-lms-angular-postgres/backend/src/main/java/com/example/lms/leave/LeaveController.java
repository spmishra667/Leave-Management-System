package com.example.lms.leave;

import com.example.lms.leave.dto.ApplyLeaveRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;
    private final LeaveRequestRepository leaveRequestRepository;

    public LeaveController(LeaveService leaveService, LeaveRequestRepository leaveRequestRepository) {
        this.leaveService = leaveService;
        this.leaveRequestRepository = leaveRequestRepository;
    }

    @PostMapping
    public ResponseEntity<LeaveRequest> apply(@Validated @RequestBody ApplyLeaveRequest req) {
        return ResponseEntity.ok(leaveService.apply(req));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<LeaveRequest> approve(@PathVariable Long id, @RequestParam(required = false) String note) {
        return ResponseEntity.ok(leaveService.approve(id, note));
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<LeaveRequest> reject(@PathVariable Long id, @RequestParam(required = false) String note) {
        return ResponseEntity.ok(leaveService.reject(id, note));
    }

    @GetMapping
    public List<LeaveRequest> list(@RequestParam(required = false) Long employeeId) {
        if (employeeId == null) {
            return leaveRequestRepository.findAll();
        } else {
            // naive filter at repo level (could be query method)
            return leaveRequestRepository.findAll().stream()
                    .filter(l -> l.getEmployee().getId().equals(employeeId))
                    .toList();
        }
    }

    @GetMapping("/{id}")
    public LeaveRequest get(@PathVariable Long id) {
        return leaveRequestRepository.findById(id).orElseThrow();
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }
}
