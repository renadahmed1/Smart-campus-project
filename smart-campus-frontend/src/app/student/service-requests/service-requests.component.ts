import { Component, OnInit } from '@angular/core';
import { DashboardService } from '../../core/services/dashboard.service';

@Component({
  selector: 'app-service-requests',
  templateUrl: './service-requests.component.html',
  styleUrls: ['./service-requests.component.css']
})
export class ServiceRequestsComponent implements OnInit {
  serviceRequests: any[] = [];
  serviceTypes: any[] = [];
  isLoading = false;
  isSubmitting = false;
  cancellingRequestId: number | null = null;
  showRequestForm = false;
  errorMessage = '';
  actionMessage = '';
  newRequest = {
    serviceTypeId: null as number | null,
    description: ''
  };
  constructor(private dashboardService: DashboardService) { }
  ngOnInit(): void {
    this.loadServiceRequests();
    this.loadServiceTypes();
  }
  loadServiceRequests(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.dashboardService.getServiceRequests().subscribe({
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
  loadServiceTypes(): void {
    this.dashboardService.getServiceTypes().subscribe({
      next: (data) => {
        this.serviceTypes = data;
      },
      error: (error) => {
        console.error('Error loading service types:', error);
        this.errorMessage = 'Failed to load service types.';
      }
    });
  }
  toggleRequestForm(): void {
    this.showRequestForm = !this.showRequestForm;
    this.errorMessage = '';
    this.actionMessage = '';
  }
  createServiceRequest(): void {
    this.errorMessage = '';
    this.actionMessage = '';
    if (this.newRequest.serviceTypeId === null || !this.newRequest.description.trim()) {
      this.errorMessage = 'Please select a service and enter a description.';
      return;
    }
    this.isSubmitting = true;
    this.dashboardService.createServiceRequest(this.newRequest).subscribe({
      next: (response) => {
        this.serviceRequests.unshift(response);
        this.newRequest = {
          serviceTypeId: null,
          description: ''
        };
        this.showRequestForm = false;
        this.isSubmitting = false;
        this.actionMessage = 'Service request submitted successfully!';
      },
      error: (error) => {
        console.error('Error creating service request:', error);
        this.errorMessage = error.error?.message || 'Failed to submit service request.';
        this.isSubmitting = false;
      }
    });
  }
  cancelServiceRequest(id: number): void {
    this.errorMessage = '';
    this.actionMessage = '';
    this.cancellingRequestId = id;
    this.dashboardService.cancelServiceRequest(id).subscribe({
      next: (response) => {
        const index = this.serviceRequests.findIndex(request => request.id === id);
        if (index !== -1) {
          this.serviceRequests[index] = response;
        }
        this.cancellingRequestId = null;
        this.actionMessage = 'Service request cancelled successfully.';
      },
      error: (error) => {
        console.error('Error cancelling service request:', error);
        this.errorMessage = error.error?.message || 'Failed to cancel service request.';
        this.cancellingRequestId = null;
      }
    });
  }
}