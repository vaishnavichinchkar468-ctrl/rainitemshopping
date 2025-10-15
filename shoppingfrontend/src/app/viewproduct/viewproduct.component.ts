import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { Product } from '../models/product';
import { ProductService } from '../services/product.service';
import { CommonModule } from '@angular/common';
import { NavbarComponent } from "../navbar/navbar.component";

@Component({
  selector: 'app-viewproduct',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './viewproduct.component.html',
  styleUrl: './viewproduct.component.css'
})
export class ViewproductComponent {
 pro: Product = new Product();

  parr:Product[]=[]
  constructor(private ps: ProductService,private router:Router) 
  {

  }

  ngOnInit(): void {
    this.getproduct()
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
