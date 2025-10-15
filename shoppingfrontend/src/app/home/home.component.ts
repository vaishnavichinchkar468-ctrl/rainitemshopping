import { Component, OnInit } from '@angular/core';
import { NavbarComponent } from "../navbar/navbar.component";
import { RouterLink } from "@angular/router";
import { CarouselComponent } from "../carousel/carousel.component";
import { Product } from '../models/product';
import { ProductService } from '../services/product.service';
import { ProductcartService } from '../services/productcart.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [NavbarComponent, RouterLink, CarouselComponent,CommonModule],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent implements OnInit{

   parr: Product[] = [];
  
     pemail=localStorage.getItem("semail")

     email = localStorage.getItem('email');
  
    constructor(private ps: ProductService,private cartservice:ProductcartService) {}
  

  showcat(pcat:any)
{
  this.ps.getallemps().subscribe(data=>{
    if(data.length>0)
    {
      this.parr=data
      this.parr=this.parr.filter(c=>c.pname==pcat)
      console.log(this.parr)
    }
  })
}


ngOnInit(): void {
  this.ps.getallemps().subscribe(data=>{
    if(data.length>0)
    {
      this.parr = data.filter((p: Product) => p.category === 'men');
      console.log(this.parr)
    }
  })
}
}



