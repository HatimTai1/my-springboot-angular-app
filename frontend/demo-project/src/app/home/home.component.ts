import { Component, OnInit } from '@angular/core';
import { UserService } from '../user.service';
import { AuthService } from '../auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss']
})
export class HomeComponent implements OnInit {
  users: any[] = [];

  // form fields
  username = '';
  mobileNo = '';
  address = '';
  skills = '';
  hobbies = '';
  file: File | null = null;

  constructor(private userService: UserService, public auth: AuthService, private router: Router) {}

  ngOnInit() {
    this.loadUsers();
  }

  loadUsers() {
    this.userService.getUsers().subscribe(users => this.users = users);
  }

  onFileChange(event: any) {
    this.file = event.target.files[0];
  }

  submit() {
    const userDetail = {
      username: this.username,
      mobileNo: this.mobileNo,
      address: this.address,
      skills: this.skills,
      hobbies: this.hobbies
    };
    const formData = new FormData();
    formData.append('userDetail', new Blob([JSON.stringify(userDetail)], { type: 'application/json' }));
    if (this.file) {
      formData.append('file', this.file);
    }
    this.userService.saveUser(formData).subscribe(() => {
      this.loadUsers();
      this.username = this.mobileNo = this.address = this.skills = this.hobbies = '';
      this.file = null;
    });
  }

  export() {
    this.userService.exportUsers().subscribe(blob => {
      const a = document.createElement('a');
      const url = window.URL.createObjectURL(blob);
      a.href = url;
      a.download = 'users.xlsx';
      a.click();
      window.URL.revokeObjectURL(url);
    });
  }

  logout() {
    this.auth.logout();
    this.router.navigate(['/']);
  }
}
