import { Component, OnInit } from '@angular/core';
import { DashboardService } from '../../core/services/dashboard.service';

@Component({
  selector: 'app-bookings',
  templateUrl: './bookings.component.html',
  styleUrls: ['./bookings.component.css']
})
export class BookingsComponent implements OnInit {
  showBookingForm = false;
  facilities: any[] = [];
  newBooking = {
    facilityId: null as number | null,
    bookingDate: '',
    startTime: '',
    endTime: '',
    purpose: ''
  };
  bookings: any[] = [];
  isLoading: boolean = false;
  errorMessage: string = '';
  actionMessage: string = '';
  cancellingBookingId: number | null = null;
  constructor(private dashboardService: DashboardService) { }
  ngOnInit(): void {
    this.loadBookings();
    this.loadFacilities();
  }
  toggleBookingForm(): void {
  this.showBookingForm = !this.showBookingForm;
  }
  loadBookings(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.dashboardService.getBookings().subscribe({
      next: (response) => {
        this.bookings = response;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading bookings:', error);
        this.errorMessage = 'Failed to load bookings. Please try again.';
        this.isLoading = false;
      }
    });
  }
  loadFacilities(): void {
    this.dashboardService.getFacilities().subscribe({
      next: (response) => {
        this.facilities = response;
      },
      error: (error) => {
        console.error('Error loading facilities:', error);
        this.actionMessage = 'Failed to load facilities.';
      }
    });
  }
  createBooking(): void {
    this.actionMessage = '';
    this.errorMessage = '';
    this.dashboardService.createBooking(this.newBooking).subscribe({
      next: (response) => {
        this.bookings.unshift(response);
        this.newBooking = {
          facilityId: null,
          bookingDate: '',
          startTime: '',
          endTime: '',
          purpose: ''
        };
        this.showBookingForm = false;
        this.actionMessage = 'Booking created successfully! Your booking is pending approval.';
      },
      error: (error) => {
        console.error('Error creating booking:', error);
        this.actionMessage = error.error?.message || 'Failed to create booking.';
      }
    });
  }
  cancelBooking(booking: any): void {
    const confirmed = confirm(
      'Are you sure you want to cancel this booking?'
    );
    if (!confirmed) {
      return;
    }
    this.cancellingBookingId = booking.id;
    this.actionMessage = '';
    this.dashboardService.cancelBooking(booking.id).subscribe({
      next: (response) => {
        const index = this.bookings.findIndex(
          item => item.id === booking.id
        );
        if (index !== -1) {
          this.bookings[index] = response;
        }
        this.cancellingBookingId = null;
        this.actionMessage = 'Booking cancelled successfully.';
      },
      error: (error) => {
        console.error('Error cancelling booking:', error);
        this.cancellingBookingId = null;
        this.actionMessage = error.error?.message || 'Failed to cancel booking.';
      }
    });
  }
}
