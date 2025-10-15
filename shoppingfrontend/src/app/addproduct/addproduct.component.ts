import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Product } from '../models/product';
import { ProductService } from '../services/product.service';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { NavbarComponent } from '../navbar/navbar.component';

@Component({
  selector: 'app-addproduct',
  standalone: true,
  imports: [FormsModule, CommonModule, NavbarComponent],
  templateUrl: './addproduct.component.html',
  styleUrls: ['./addproduct.component.css']
})
export class AddproductComponent implements OnInit{
 
  pro: Product = new Product();

  parr:Product[]=[]
  constructor(private ps: ProductService,private router:Router) 
  {

  }

  ngOnInit(): void {
    this.getproduct()
  }

 submitdata() {
  console.log("Submitting product:", this.pro);
  this.ps.addem(this.pro).subscribe(data => {
    if (data != null) {
      alert("Product added successfully");
      this.pro = new Product();
    }
  });
}

delproduct(pid:any)
{
this.ps.del(pid).subscribe(data=>{
  alert("Product deleted")
  this.getproduct()
})
}

getproduct()
{
  this.ps.getallemps().subscribe(data=>{
      if(data.length>0)
      {
        this.parr=data
      }
    })
}

updatepro(pid:any)
{
this.router.navigate(["/upproduct",pid])
}

}
