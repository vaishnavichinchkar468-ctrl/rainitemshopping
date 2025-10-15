import { Component, OnInit } from '@angular/core';
import { Register } from '../models/register';
import { RegisterService } from '../services/register.service';
import { CommonModule } from '@angular/common';
import { NavbarComponent } from "../navbar/navbar.component";

@Component({
  selector: 'app-viewregister',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './viewregister.component.html',
  styleUrl: './viewregister.component.css'
})
export class ViewregisterComponent implements OnInit{
  rarr:Register[]=[]
  constructor(private rs:RegisterService)
  {

  }

  ngOnInit(): void {
    this.rs.getallemps().subscribe(data=>{
      if(data.length>0)
      {
        this.rarr=data
      }
    })
  }

}
