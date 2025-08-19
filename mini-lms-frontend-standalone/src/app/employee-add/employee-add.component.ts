import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { EmployeeService } from '../services/employees.service';

@Component({
  selector: 'app-employee-add',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './employee-add.component.html'
})
export class EmployeeAddComponent {
  model = {
    name: '',
    email: '',
    department: '',
    joiningDate: ''
  };
  saving = false;
  message = '';

  constructor(private employees: EmployeeService) {}

  submit(f: NgForm) {
    if (f.invalid) return;
    this.saving = true;
    this.message = '';
    this.employees.create(this.model as any).subscribe({
      next: (emp: any) => {
        this.message = `✅ Employee created (id: ${emp?.id ?? 'NA'})`;
        this.model = { name: '', email: '', department: '', joiningDate: '' };
        f.resetForm();
      },
      error: (err) => {
        this.message = '❌ ' + (err?.error?.message || err?.statusText || 'Error creating employee');
      }
    }).add(() => this.saving = false);
  }
}
