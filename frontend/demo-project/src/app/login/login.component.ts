import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../auth.service';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  username = '';
  password = '';
  error = '';

  constructor(private auth: AuthService, private router: Router, private http: HttpClient) {}

  login() {
    this.auth.setCredentials(this.username, this.password);
    this.http.get('http://localhost:8080/api/users', { headers: this.auth.getHeaders() })
      .subscribe({
        next: () => this.router.navigate(['/home']),
        error: () => this.error = 'Invalid username or password'
      });
  }

  clear() {
    this.username = '';
    this.password = '';
    this.error = '';
  }
}
