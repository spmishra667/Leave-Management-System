import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { EmployeeService } from '../../services/employees.service';

@Component({
  selector: 'app-employee',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './employee.component.html'
})
export class EmployeeComponent {
  employee = {
    name: '',
    email: '',
    department: '',
    joiningDate: ''
  };

  constructor(private empService: EmployeeService) {}

  saveEmployee() {
    this.empService.addEmployee({ ...this.employee });
    alert('Employee added successfully!');
    this.employee = { name: '', email: '', department: '', joiningDate: '' };
  }
}
