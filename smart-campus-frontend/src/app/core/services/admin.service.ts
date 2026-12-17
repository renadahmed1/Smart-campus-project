import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
@Injectable({
  providedIn: 'root'
})
export class AdminService {
  private adminApi = 'http://localhost:8080/api/admin';
  constructor(private http: HttpClient) { }
  getBookings(): Observable<any[]> {
    return this.http.get<any[]>(`${this.adminApi}/bookings`);
  }
  getPendingBookings(): Observable<any[]> {
    return this.http.get<any[]>(`${this.adminApi}/bookings/pending`);
  }
  approveBooking(id: number): Observable<any> {
    return this.http.patch(`${this.adminApi}/bookings/${id}/approve`, {});
  }
  rejectBooking(id: number): Observable<any> {
    return this.http.patch(`${this.adminApi}/bookings/${id}/reject`, {});
  }
  getServiceRequests(): Observable<any[]> {
    return this.http.get<any[]>(`${this.adminApi}/service-requests`);
  }
  approveServiceRequest(id: number): Observable<any> {
    return this.http.patch(`${this.adminApi}/service-requests/${id}/approve`, {});
  }
  rejectServiceRequest(id: number): Observable<any> {
    return this.http.patch(`${this.adminApi}/service-requests/${id}/reject`, {});
  }
  getFacilities(): Observable<any[]> {
    return this.http.get<any[]>(`${this.adminApi}/facilities`);
  }
  addFacility(data: any): Observable<any> {
    return this.http.post(`${this.adminApi}/facilities`, data);
  }
  updateFacility(id: number, data: any): Observable<any> {
    return this.http.put(`${this.adminApi}/facilities/${id}`, data);
  }
  deactivateFacility(id: number): Observable<any> {
    return this.http.patch(`${this.adminApi}/facilities/${id}/deactivate`, {});
  }
}
