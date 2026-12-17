import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../core/services/admin.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  totalBookings: number = 0;
  pendingBookings: number = 0;
  totalServiceRequests: number = 0;
  totalFacilities: number = 0;
  constructor(private adminService: AdminService) { }
  ngOnInit(): void {
    this.loadDashboardData();
  }
  loadDashboardData(): void {
    this.adminService.getBookings().subscribe({
      next: (data) => {
        this.totalBookings = data.length;
      },
      error: (error) => {
        console.error('Error loading bookings:', error);
      }
    });
    this.adminService.getPendingBookings().subscribe({
      next: (data) => {
        this.pendingBookings = data.length;
      },
      error: (error) => {
        console.error('Error loading pending bookings:', error);
      }
    });
    this.adminService.getServiceRequests().subscribe({
      next: (data) => {
        this.totalServiceRequests = data.length;
      },
      error: (error) => {
        console.error('Error loading service requests:', error);
      }
    });
    this.adminService.getFacilities().subscribe({
      next: (data) => {
        this.totalFacilities = data.length;
      },
      error: (error) => {
        console.error('Error loading facilities:', error);
      }
    });
  }
}