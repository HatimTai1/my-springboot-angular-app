import { Injectable } from '@angular/core';
import { HttpHeaders } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private authHeader: string = '';

  setCredentials(username: string, password: string) {
    this.authHeader = 'Basic ' + btoa(username + ':' + password);
  }

  getHeaders() {
    return new HttpHeaders({
      Authorization: this.authHeader
    });
  }

  isLoggedIn(): boolean {
    return this.authHeader !== '';
  }
  logout() {
    this.authHeader = '';
  }
}
