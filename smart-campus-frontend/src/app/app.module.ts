import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
// Authentication
import { LoginComponent } from './auth/login/login.component';
import { RegisterComponent } from './auth/register/register.component';
// Student Components
import { DashboardComponent as StudentDashboardComponent } from './student/dashboard/dashboard.component';
import { BookingsComponent as StudentBookingsComponent } from './student/bookings/bookings.component';
import { ServiceRequestsComponent as StudentServiceRequestsComponent } from './student/service-requests/service-requests.component';
// Admin Components
import { DashboardComponent as AdminDashboardComponent } from './admin/dashboard/dashboard.component';
import { BookingsComponent as AdminBookingsComponent } from './admin/bookings/bookings.component';
import { ServiceRequestsComponent as AdminServiceRequestsComponent } from './admin/service-requests/service-requests.component';
import { FacilitiesComponent as AdminFacilitiesComponent } from './admin/facilities/facilities.component';
// Interceptor
import { AuthInterceptor } from './core/interceptors/auth.interceptor';
@NgModule({
  declarations: [
    AppComponent,
    // Authentication
    LoginComponent,
    RegisterComponent,
    // Student
    StudentDashboardComponent,
    StudentBookingsComponent,
    StudentServiceRequestsComponent,
    // Admin
    AdminDashboardComponent,
    AdminBookingsComponent,
    AdminServiceRequestsComponent,
    AdminFacilitiesComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [
    {
      provide: HTTP_INTERCEPTORS,
      useClass: AuthInterceptor,
      multi: true
    }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { 
  
}