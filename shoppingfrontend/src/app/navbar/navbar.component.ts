import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Router, RouterLink, NavigationEnd } from '@angular/router';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, CommonModule],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent implements OnInit {
  userType: string = 'guest'; // 'guest' | 'user' | 'admin'

  constructor(private router: Router) { }

  ngOnInit(): void {
    // Reacts to every route change
    this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        this.checkUserType();
      }
    });

    // Also check immediately on load
    this.checkUserType();
  }

  checkUserType() {
    const userEmail = localStorage.getItem('semail');
    const adminEmail = localStorage.getItem('emailid');

    console.log('--- DEBUG LOCALSTORAGE ---');
    console.log('semail:', userEmail);
    console.log('emailid:', adminEmail);

    if (adminEmail) {
      this.userType = 'admin';
    } else if (userEmail) {
      this.userType = 'user';
    } else {
      this.userType = 'guest';
    }

    console.log('userType selected:', this.userType);
  }


  logout() {
    localStorage.removeItem('semail');
    this.userType = 'guest';
    this.router.navigate(['/login']);
  }

  alogout() {
    localStorage.removeItem('emailid');
    this.userType = 'guest';
    this.router.navigate(['/adminlogin']);
  }

}