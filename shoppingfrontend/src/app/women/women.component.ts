import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductService } from '../services/product.service';
import { Product } from '../models/product';
import { NavbarComponent } from "../navbar/navbar.component";

@Component({
  selector: 'app-women',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './women.component.html',
  styleUrls: ['./women.component.css']
})
export class WomenComponent implements OnInit {
  parr: Product[] = [];

  email=localStorage.getItem("semail")
  
  constructor(private ps: ProductService) {}

  ngOnInit(): void {
    this.loadProducts();
  }

  loadProducts() {
    this.ps.getallemps().subscribe(data => {
      console.log("All products:", data);
      this.parr = data.filter(
        (p: Product) => p.category?.trim().toLowerCase() === 'women'
      );
      console.log("Filtered women products:", this.parr);
    });
  }
}
