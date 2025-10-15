import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductService } from '../services/product.service';
import { Product } from '../models/product';
import { NavbarComponent } from "../navbar/navbar.component";

@Component({
  selector: 'app-kids',
  standalone: true,
  imports: [CommonModule, NavbarComponent],
  templateUrl: './kids.component.html',
  styleUrls: ['./kids.component.css']
})
export class KidsComponent implements OnInit {
  parr: Product[] = [];

  email = localStorage.getItem("semail")

  constructor(private ps: ProductService) { }

  ngOnInit(): void {
    this.loadProducts();
  }

  loadProducts() {
    this.ps.getallemps().subscribe(data => {
      console.log("All products:", data);
      this.parr = data.filter(
        (p: Product) => p.category?.trim().toLowerCase() === 'kids'
      );
      console.log("Filtered kids products:", this.parr);
    });
  }
}
