import { Component, OnInit } from '@angular/core';
import { LeaveService } from '../services/leaves.service';

@Component({
  selector: 'app-leave-list',
  templateUrl: './leave-list.component.html',
  styleUrls: ['./leave-list.component.css']
})
export class LeaveListComponent implements OnInit {
  leaves: any[] = [];

  constructor(private leaveService: LeaveService) {}

  ngOnInit(): void {
    this.loadLeaves();
  }

  loadLeaves(): void {
    this.leaveService.getAll().subscribe({
      next: (data) => {
        console.log("Leaves fetched:", data); // debugging ke liye
        this.leaves = data;
      },
      error: (err) => {
        console.error("Error fetching leaves", err);
      }
    });
  }
}
