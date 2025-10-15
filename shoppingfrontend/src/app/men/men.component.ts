import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductService } from '../services/product.service';
import { Product } from '../models/product';
import { NavbarComponent } from "../navbar/navbar.component";
import { ProductcartService } from '../services/productcart.service';
import { Productcart } from '../models/productcart';

@Component({
  selector: 'app-men',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './men.component.html',
  styleUrls: ['./men.component.css']
})
export class MenComponent implements OnInit {
  parr: Product[] = [];

  email = localStorage.getItem("semail")

  constructor(private ps: ProductService, private cartservice: ProductcartService) { }

  ngOnInit(): void {
    this.loadProducts();
  }

  loadProducts() {
    this.ps.getallemps().subscribe(data => {
      console.log("All products from backend:", data);
      this.parr = data.filter((p: Product) => p.category?.toLowerCase() === 'men');
      console.log("Filtered men products:", this.parr);
    });
  }

  addToCart(product: Product) {
    if (!this.email) {
      alert('Please login first!');
      return;
    }

    const cartItem: Productcart = {
      cartid: 0, // backend generates ID
      pname: product.pname,
      price: product.price,
      amt: product.price, // total amount initially = price
      email: this.email
    };

    this.cartservice.addem(cartItem).subscribe(
      data => {
        alert(`${product.pname} added to cart`);
      },
      err => {
        console.error(err);
        alert("Failed to add to cart");
      }
    );
  }

  showcat(pcat: any) {
    this.ps.getallemps().subscribe(data => {
      if (data.length > 0) {
        this.parr = data
        this.parr = this.parr.filter(c => c.pname == pcat)
        console.log(this.parr)
      }
    })

  }
}
