import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

@Injectable({ providedIn: 'root' })
export class UserService {
  private baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient, private auth: AuthService) {}

  getUsers(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/users`, {
      headers: this.auth.getHeaders()
    });
  }

  saveUser(formData: FormData): Observable<any> {
    return this.http.post(`${this.baseUrl}/users`, formData, {
      headers: this.auth.getHeaders()
    });
  }

  exportUsers(): Observable<Blob> {
    return this.http.get(`${this.baseUrl}/users/export`, {
      headers: this.auth.getHeaders(),
      responseType: 'blob'
    });
  }
}
