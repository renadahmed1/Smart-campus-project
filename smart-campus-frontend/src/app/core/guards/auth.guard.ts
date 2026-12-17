import { Injectable } from '@angular/core';
import {ActivatedRouteSnapshot,CanActivate,Router,RouterStateSnapshot} from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {
  constructor(private router: Router) {}
  canActivate(route: ActivatedRouteSnapshot,state: RouterStateSnapshot): boolean {
    const token = sessionStorage.getItem('token');
    const userData = sessionStorage.getItem('user');
    if (!token || !userData) {
      this.router.navigate(['/login']);
      return false;
    }
    const user = JSON.parse(userData);
    const requiredRole = route.data['role'];
    if (requiredRole && user.role !== requiredRole) {
      if (user.role === 'STUDENT') {
        this.router.navigate(['/student/dashboard']);
      } else if (user.role === 'ADMIN') {
        this.router.navigate(['/admin/dashboard']);
      } else {
        this.router.navigate(['/login']);
      }
      return false;
    }
    return true;
  }
}
