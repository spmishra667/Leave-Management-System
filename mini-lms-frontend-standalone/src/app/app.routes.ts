import { Routes } from '@angular/router';
import { EmployeeAddComponent } from './employee-add/employee-add.component';
import { LeaveListComponent } from './leaves/leave-list.component';


export const routes: Routes = [
  { path: '', redirectTo: 'leaves', pathMatch: 'full' },

  // Lists & forms
  { path: 'leaves', component: LeaveListComponent },

  { path: 'employee-add', component: EmployeeAddComponent },
  { path: 'leaves', loadComponent: () => import('./leaves/leave-list.component').then(m => m.LeaveListComponent) },
  { path: 'apply',  loadComponent: () => import('./leaves/leave-apply.component').then(m => m.LeaveApplyComponent) },

  { path: 'employees', loadComponent: () => import('./employees/employee-list.component').then(m => m.EmployeeListComponent) },

  // Optional: check balance page
  { path: 'employee/balance', loadComponent: () => import('./employee-balance/employee-balance.component').then(m => m.EmployeeBalanceComponent) },        
  { path: '**', redirectTo: 'leaves' }
];
