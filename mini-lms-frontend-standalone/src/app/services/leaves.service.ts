import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class LeaveService {
  private baseUrl = 'http://localhost:8080/api/leaves';  // apne backend ka URL
  // getAllLeaves: any;

  constructor(private http: HttpClient) {}

  // ✅ Apply Leave (POST)
  applyLeave(leave: any): Observable<any> {
    return this.http.post(`${this.baseUrl}`, leave);
  }

  // ✅ Get All Leave Requests
  getAll(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}`);
  }

  // ✅ Update Leave Status (Approve/Reject)
  updateStatus(id: number, status: string): Observable<any> {
    return this.http.put(`${this.baseUrl}/${id}/status`, { status });
  }
}
