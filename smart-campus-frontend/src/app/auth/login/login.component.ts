import { Component, OnInit } from '@angular/core';
import { AuthService } from '../../core/services/auth.service';
import { Router } from '@angular/router';
import { NgForm } from '@angular/forms';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {
  showPassword: boolean = false;
  email: string = '';
  password: string = '';
  errorMessage: string = '';
  constructor(private authService: AuthService,private router: Router) { }
  ngOnInit(): void {
  }
  onLogin(form: NgForm): void{
    this.errorMessage = '';
    if(form.invalid){
      this.errorMessage = 'Please enter a valid email and password';
      return;
    }
    const loginData = {
      email : this.email,
      password : this.password
    };
    this.authService.login(loginData).subscribe({
      next: (response) => {
        sessionStorage.setItem('token',response.token);
        sessionStorage.setItem('user',JSON.stringify(response.user));
        if(response.user.role === 'STUDENT') 
          this.router.navigate(['/student/dashboard']);
        else if(response.user.role === 'ADMIN')
          this.router.navigate(['/admin/dashboard'])
      },
      error: (error)=>{
        this.errorMessage = error.error?.message || 'Invalid email or password.';
      }
    });
  }
}