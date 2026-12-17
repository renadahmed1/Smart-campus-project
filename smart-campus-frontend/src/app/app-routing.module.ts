import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login.component';
import { RegisterComponent } from './auth/register/register.component';
// student
import { DashboardComponent as StudentDashboardComponent } from './student/dashboard/dashboard.component';
import { BookingsComponent as StudentBookingsComponent } from './student/bookings/bookings.component';
import { ServiceRequestsComponent as StudentServiceRequestsComponent } from './student/service-requests/service-requests.component';
// admin
import { DashboardComponent as AdminDashboardComponent } from './admin/dashboard/dashboard.component';
import { FacilitiesComponent as AdminFacilitiesComponent } from './admin/facilities/facilities.component';
import { BookingsComponent as AdminBookingsComponent } from './admin/bookings/bookings.component';
import { ServiceRequestsComponent as AdminServiceRequestsComponent } from './admin/service-requests/service-requests.component';
// auth
import { AuthGuard } from './core/guards/auth.guard';
const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  // Student Routes
  { path: 'student/dashboard', component: StudentDashboardComponent, canActivate: [AuthGuard],data: { role: 'STUDENT' }},
  { path: 'student/bookings', component: StudentBookingsComponent, canActivate: [AuthGuard],data: { role: 'STUDENT' }},
  { path: 'student/service-requests',component: StudentServiceRequestsComponent,canActivate: [AuthGuard],data: { role: 'STUDENT' }},
  // Admin Routes
  { path: 'admin/dashboard',component: AdminDashboardComponent,canActivate: [AuthGuard],data: { role: 'ADMIN' }},
  { path: 'admin/facilities',component: AdminFacilitiesComponent,canActivate: [AuthGuard],data: { role: 'ADMIN' }},
  { path: 'admin/bookings',component: AdminBookingsComponent,canActivate: [AuthGuard],data: { role: 'ADMIN' }},
  { path: 'admin/service-requests',component: AdminServiceRequestsComponent,canActivate: [AuthGuard],data: { role: 'ADMIN' }},
  { path: '**', redirectTo: 'login' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
