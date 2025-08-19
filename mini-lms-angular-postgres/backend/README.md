# Mini Leave Management System — Backend (Spring Boot + PostgreSQL)

**Date:** 2025-08-17

## Features
- Add employees (name, email, department, joining date)
- Apply, approve, reject leaves
- Track leave balance per employee
- Validations: invalid dates, before-joining, overlap, insufficient balance, not found
- CORS enabled for Angular frontend on `http://localhost:4200`

## Prerequisites
- Java 17
- Maven 3.9+
- PostgreSQL 14+

## Setup
1. Create a database and (optionally) a dedicated user:
   ```sql
   CREATE DATABASE mini_lms;
   CREATE USER mini_lms_user WITH ENCRYPTED PASSWORD 'mini_lms_pass';
   GRANT ALL PRIVILEGES ON DATABASE mini_lms TO mini_lms_user;
   ```

2. Configure env vars (recommended) or edit `src/main/resources/application.properties`:
   ```bash
   set DB_URL=jdbc:postgresql://localhost:5432/mini_lms
   set DB_USERNAME=mini_lms_user
   set DB_PASSWORD=mini_lms_pass
   set ALLOWED_ORIGIN=http://localhost:4200
   ```

3. Start backend:
   ```bash
   mvn spring-boot:run
   ```

## API Endpoints (Samples)

### Create Employee
```
POST /api/employees
Content-Type: application/json

{
  "name": "Riya Sharma",
  "email": "riya@example.com",
  "department": "Engineering",
  "joiningDate": "2025-01-15"
}
```
Response `200 OK`:
```json
{ "id": 1, "name": "Riya Sharma", "email": "riya@example.com",
  "department":"Engineering","joiningDate":"2025-01-15","leaveBalance":24 }
```

### List Employees
```
GET /api/employees
```

### Get Leave Balance
```
GET /api/employees/1/balance
```
Response:
```json
{ "employeeId": 1, "leaveBalance": 24 }
```

### Apply Leave
```
POST /api/leaves
Content-Type: application/json

{ "employeeId": 1, "startDate": "2025-03-05", "endDate": "2025-03-07", "reason": "Trip" }
```
Edge cases auto-validated:
- end < start → 400
- start < joiningDate → 400
- overlap with PENDING/APPROVED → 400
- days > balance → 400

### Approve / Reject
```
POST /api/leaves/10/approve?note=ok
POST /api/leaves/10/reject?note=policy
```

### List Leaves
```
GET /api/leaves          # all
GET /api/leaves?employeeId=1
```

## Assumptions
- Leave quota starts at **24 days** per employee; approving deducts balance.
- Days counted as **inclusive calendar days** (weekends/holidays not excluded) for MVP.
- No authentication/roles in MVP (could add HR/Admin later).

## Potential Improvements
- AuthN/AuthZ (JWT), roles (Employee/Manager/HR)
- Business-days calculation & holiday calendar
- Accrual policies, carry-forward, half-days
- Email/Slack notifications, audit logs
- Pagination/filtering on list APIs
- Flyway migrations
