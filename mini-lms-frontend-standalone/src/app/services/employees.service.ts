import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {
  private baseUrl = 'http://localhost:8080/api/employees';
  updateLeaveBalance: any;
    balance: any;
  addEmployee: any;

  constructor(private http: HttpClient) {}

  // ✅ Create Employee
  create(employee: any): Observable<any> {
    return this.http.post(`${this.baseUrl}`, employee);
  }

  // ✅ Get All Employees
  getAll(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}`);
  }

  // ✅ Get Employee by ID
  get(id: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/${id}`);
  }

  // ✅ Update Employee
  update(id: number, employee: any): Observable<any> {
    return this.http.put(`${this.baseUrl}/${id}`, employee);
  }

  // ✅ Delete Employee
  delete(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${id}`);
  }
}
