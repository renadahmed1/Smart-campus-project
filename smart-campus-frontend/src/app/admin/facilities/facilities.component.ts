import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../core/services/admin.service';

@Component({
  selector: 'app-facilities',
  templateUrl: './facilities.component.html',
  styleUrls: ['./facilities.component.css']
})
export class FacilitiesComponent implements OnInit {
  facilities: any[] = [];
  isLoading: boolean = false;
  isSaving: boolean = false;
  showForm: boolean = false;
  isEditMode: boolean = false;
  editingFacilityId: number | null = null;
  successMessage: string = '';
  errorMessage: string = '';
  facilityForm: any = {
    name: '',
    type: 'ROOM',
    location: '',
    capacity: null,
    isActive: true
  };
  constructor(private adminService: AdminService) { }
  ngOnInit(): void {
    this.loadFacilities();
  }
  loadFacilities(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.adminService.getFacilities().subscribe({
      next: (data: any[]) => {
        this.facilities = data;
        this.isLoading = false;
      },
      error: (error: any) => {
        console.error('Error loading facilities:', error);
        this.errorMessage = 'Failed to load facilities.';
        this.isLoading = false;
      }
    });
  }
  openAddForm(): void {
    this.isEditMode = false;
    this.editingFacilityId = null;
    this.facilityForm = {
      name: '',
      type: 'ROOM',
      location: '',
      capacity: null,
      isActive: true
    };
    this.showForm = true;
    this.successMessage = '';
    this.errorMessage = '';
  }
  openEditForm(facility: any): void {
    this.isEditMode = true;
    this.editingFacilityId = facility.id;
    this.facilityForm = {
      name: facility.name,
      type: facility.type,
      location: facility.location,
      capacity: facility.capacity,
      isActive: facility.isActive
    };
    this.showForm = true;
    this.successMessage = '';
    this.errorMessage = '';
  }
  closeForm(): void {
    this.showForm = false;
    this.editingFacilityId = null;
  }
  saveFacility(): void {
    this.isSaving = true;
    this.successMessage = '';
    this.errorMessage = '';
    if (this.isEditMode && this.editingFacilityId !== null) {
      this.adminService.updateFacility(
        this.editingFacilityId,
        this.facilityForm
      ).subscribe({
        next: () => {
          this.successMessage = 'Facility updated successfully!';
          this.isSaving = false;
          this.closeForm();
          this.loadFacilities();
        },
        error: (error: any) => {
          console.error('Error updating facility:', error);
          this.errorMessage = 'Failed to update facility.';
          this.isSaving = false;
        }
      });
    } else {
      this.adminService.addFacility(this.facilityForm).subscribe({
        next: () => {
          this.successMessage = 'Facility added successfully!';
          this.isSaving = false;
          this.closeForm();
          this.loadFacilities();
        },
        error: (error: any) => {
          console.error('Error adding facility:', error);
          this.errorMessage = 'Failed to add facility.';
          this.isSaving = false;
        }
      });

    }
  }
  deactivateFacility(id: number): void {
    const confirmed = confirm('Are you sure you want to deactivate this facility?');
    if (!confirmed) {
      return;
    }
    this.successMessage = '';
    this.errorMessage = '';
    this.adminService.deactivateFacility(id).subscribe({
      next: () => {
        this.successMessage = 'Facility deactivated successfully!';
        this.loadFacilities();
      },
      error: (error: any) => {
        console.error('Error deactivating facility:', error);
        this.errorMessage = 'Failed to deactivate facility.';
      }
    });
  }
}
