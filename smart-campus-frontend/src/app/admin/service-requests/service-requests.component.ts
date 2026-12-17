import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../core/services/admin.service';

@Component({
  selector: 'app-service-requests',
  templateUrl: './service-requests.component.html',
  styleUrls: ['./service-requests.component.css']
})
export class ServiceRequestsComponent implements OnInit {
  serviceRequests: any[] = [];
  isLoading: boolean = false;
  processingRequestId: number | null = null;
  successMessage: string = '';
  errorMessage: string = '';
  constructor(private adminService: AdminService) { }
  ngOnInit(): void {
    this.loadServiceRequests();
  }
  loadServiceRequests(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.adminService.getServiceRequests().subscribe({
      next: (data) => {
        this.serviceRequests = data;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading service requests:', error);
        this.errorMessage = 'Failed to load service requests.';
        this.isLoading = false;
      }
    });
  }
  approveRequest(id: number): void {
    this.processingRequestId = id;
    this.successMessage = '';
    this.errorMessage = '';
    this.adminService.approveServiceRequest(id).subscribe({
      next: () => {
        this.successMessage = 'Service request approved successfully!';
        this.processingRequestId = null;
        this.loadServiceRequests();
      },
      error: (error) => {
        console.error('Error approving service request:', error);
        this.errorMessage = 'Failed to approve service request.';
        this.processingRequestId = null;
      }
    });
  }
  rejectRequest(id: number): void {
    this.processingRequestId = id;
    this.successMessage = '';
    this.errorMessage = '';
    this.adminService.rejectServiceRequest(id).subscribe({
      next: () => {
        this.successMessage = 'Service request rejected successfully!';
        this.processingRequestId = null;
        this.loadServiceRequests();
      },
      error: (error) => {
        console.error('Error rejecting service request:', error);
        this.errorMessage = 'Failed to reject service request.';
        this.processingRequestId = null;
      }
    });
  }
}