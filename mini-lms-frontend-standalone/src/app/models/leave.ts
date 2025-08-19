export interface Leave {
  id?: number;
  employeeId: number;
  startDate: string;
  endDate: string;
  reason?: string;
  status?: 'PENDING'|'APPROVED'|'REJECTED';
  note?: string|null;
}
