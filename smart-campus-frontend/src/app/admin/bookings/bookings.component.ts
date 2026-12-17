import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../core/services/admin.service';

@Component({
  selector: 'app-bookings',
  templateUrl: './bookings.component.html',
  styleUrls: ['./bookings.component.css']
})
export class BookingsComponent implements OnInit {
  bookings: any[] = [];
  isLoading: boolean = false;
  processingBookingId: number | null = null;
  successMessage: string = '';
  errorMessage: string = '';
  constructor(private adminService: AdminService) { }
  ngOnInit(): void {
    this.loadBookings();
  }
  loadBookings(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.adminService.getBookings().subscribe({
      next: (data) => {
        this.bookings = data;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading bookings:', error);
        this.errorMessage = 'Failed to load bookings.';
        this.isLoading = false;
      }
    });
  }
  approveBooking(id: number): void {
    this.processingBookingId = id;
    this.successMessage = '';
    this.errorMessage = '';
    this.adminService.approveBooking(id).subscribe({
      next: () => {
        this.successMessage = 'Booking approved successfully!';
        this.processingBookingId = null;
        this.loadBookings();
      },
      error: (error) => {
        console.error('Error approving booking:', error);
        this.errorMessage = 'Failed to approve booking.';
        this.processingBookingId = null;
      }
    });
  }
  rejectBooking(id: number): void {
    this.processingBookingId = id;
    this.successMessage = '';
    this.errorMessage = '';
    this.adminService.rejectBooking(id).subscribe({
      next: () => {
        this.successMessage = 'Booking rejected successfully!';
        this.processingBookingId = null;
        this.loadBookings();
      },
      error: (error) => {
        console.error('Error rejecting booking:', error);
        this.errorMessage = 'Failed to reject booking.';
        this.processingBookingId = null;
      }
    });
  }
}