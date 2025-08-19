import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EmployeeService } from '../services/employees.service';


@Component({
  selector: 'app-employee-balance',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './employee-balance.component.html'
})
export class EmployeeBalanceComponent {
  employeeId: number | null = null;
  result: { employeeId: number, leaveBalance: number } | null = null;
  loading = false;
  error = '';

  constructor(private employees: EmployeeService) {}

  fetch() {
    this.result = null;
    this.error = '';
    if (!this.employeeId) { this.error = 'Enter Employee ID'; return; }
    this.loading = true;
    this.employees.balance(this.employeeId).subscribe({
      next: (res: any) => this.result = res,
      error: (err) => this.error = err?.error?.message || err?.statusText || 'Error fetching balance'
    }).add(() => this.loading = false);
  }
}
