import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

import { Router } from '@angular/router';
import { Register } from '../models/register';
import { RegisterService } from '../services/register.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'

})
export class LoginComponent {

  reg: Register = new Register()

  constructor(private rs: RegisterService, private router: Router) { }
  /*
  login = { email: '', password: '' };
  submitted = false;
*/
  onSubmit() {

    this.rs.login(this.reg.email, this.reg.password).subscribe(data => {

      if (data.length > 0) {
        alert("Login Successful")
        localStorage.setItem("semail", this.reg.email)
        localStorage.setItem("username", data[0].name)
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