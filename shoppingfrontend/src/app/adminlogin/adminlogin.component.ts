import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Adminlogin } from '../models/adminlogin';
import { AdminloginService } from '../services/adminlogin.service';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-adminlogin',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './adminlogin.component.html',
  styleUrl: './adminlogin.component.css'
})
export class AdminloginComponent {
  adm: Adminlogin = new Adminlogin()

  constructor(private ads: AdminloginService, private router: Router) {

  }
  submitdata() {

    this.ads.login(this.adm.emailid, this.adm.password).subscribe(data => {

      if (data.length > 0) {
        alert("Login Successful")
        localStorage.setItem("emailid", this.adm.emailid)
        localStorage.setItem("username", data[0].password)
        this.router.navigate(["/"]);
      }
      else {
        alert("Invalid password")

      }
    })
    /*this.submitted = true;
    console.log(this.login);*/


  }
}