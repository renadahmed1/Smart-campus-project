import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DashboardService {
  private studentApi = 'http://localhost:8080/api/student';
  constructor(private http: HttpClient) { }
  getBookings(): Observable<any[]> {
    return this.http.get<any[]>(`${this.studentApi}/bookings`);
  }
  getServiceRequests(): Observable<any[]> {
    return this.http.get<any[]>(`${this.studentApi}/service-requests`);
  }
  getFacilities(): Observable<any[]> {
    return this.http.get<any[]>(`${this.studentApi}/facilities`);
  }
  getServiceTypes(): Observable<any[]> {
    return this.http.get<any[]>(`${this.studentApi}/service-types`);
  }
  createBooking(data: any): Observable<any> {
    return this.http.post(`${this.studentApi}/bookings`, data);
  }
  cancelBooking(id: number): Observable<any> {
    return this.http.patch(
      `${this.studentApi}/bookings/${id}/cancel`,
      {}
    );
  }
  createServiceRequest(data: any): Observable<any> {
    return this.http.post(
      `${this.studentApi}/service-requests`,
      data
    );
  }
  cancelServiceRequest(id: number): Observable<any> {
    return this.http.patch(
      `${this.studentApi}/service-requests/${id}/cancel`,
      {}
    );
  }
}