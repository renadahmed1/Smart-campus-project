import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { DashboardService } from '../../core/services/dashboard.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  userName: string = '';
  bookingsCount: number = 0;
  requestsCount: number = 0;
  facilitiesCount: number = 0;
  constructor(private router: Router,private dashboardService: DashboardService) { }
  ngOnInit(): void {
    const userData = sessionStorage.getItem('user');
    if (userData) {
      const user = JSON.parse(userData);
      this.userName = user.fullName;
    }
    this.loadDashboardData();
  }
  loadDashboardData(): void {
    this.dashboardService.getBookings().subscribe({
      next: (bookings) => {
        this.bookingsCount = bookings.length;
      },
      error: (error) => {
        console.error('Error loading bookings:', error);
      }
    });
    this.dashboardService.getServiceRequests().subscribe({
      next: (requests) => {
        this.requestsCount = requests.length;
      },
      error: (error) => {
        console.error('Error loading service requests:', error);
      }
    });
    this.dashboardService.getFacilities().subscribe({
      next: (facilities) => {
        this.facilitiesCount = facilities.length;
      },
      error: (error) => {
        console.error('Error loading facilities:', error);
      }
    });
  }
  logout(): void {
    sessionStorage.removeItem('token');
    sessionStorage.removeItem('user');
    this.router.navigate(['/login']);
  }
}
