import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ProductService } from '../services/product.service';
import { Product } from '../models/product';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Productorder } from '../models/productorder';
import { ProductorderService } from '../services/productorder.service';

@Component({
  selector: 'app-myorder',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './myorder.component.html',
  styleUrl: './myorder.component.css'
})
export class MyorderComponent {
  proname=""
  pro:Productorder=new Productorder()
  constructor(private route:ActivatedRoute,private ps:ProductorderService)
  {
   this.proname=route.snapshot.params["proname"]
  }

  submitdata()
  {
this.pro.pid=this.proname
this.pro.email=localStorage.getItem("semail")
this.ps.addem(this.pro).subscribe(data=>{
  if(data!=null)
  {
    alert("Product added successfully")
  }
})

  }

}
