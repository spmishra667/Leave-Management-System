import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EmployeeService } from '../services/employees.service';
import { LeaveService } from '../services/leaves.service';

@Component({
  selector: 'app-leave-apply',
  standalone: true,   // ✅ Standalone component बना रहे हैं
  imports: [CommonModule, FormsModule],  // ✅ ngModel, ngForm आदि enable
  templateUrl: './leave-apply.component.html',
  styleUrls: ['./leave-apply.component.css']
})
export class LeaveApplyComponent implements OnInit {
  employees: any[] = [];
  leave: any = {
    empId: '',
    fromDate: '',
    toDate: '',
    reason: ''
  };

  constructor(
    private employeeService: EmployeeService,
    private leaveService: LeaveService
  ) {}

  ngOnInit(): void {
    this.loadEmployees();
  }

  loadEmployees(): void {
    this.employeeService.getAll().subscribe((data) => {
      this.employees = data;
    });
  }

  applyLeave(): void {
  const payload = {
    employeeId: Number(this.leave.empId),   // ✅ सिर्फ ID भेजनी है
    startDate: this.leave.fromDate,
    endDate: this.leave.toDate,
    reason: this.leave.reason
  };

  console.log("📤 Final Payload Sent:", payload);

  this.leaveService.applyLeave(payload).subscribe({
    next: () => {
      alert("✅ Leave Applied Successfully!");
      this.leave = { empId: '', fromDate: '', toDate: '', reason: '' }; // reset form
    },
    error: (err) => {
      console.error("❌ Error Response:", err);
      alert("⚠️ Leave Apply Failed! Check Console.");
    }
  });
}
}
