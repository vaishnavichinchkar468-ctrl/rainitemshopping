import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';
import { Product } from '../models/product';


@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css']
})
export class CartComponent implements OnInit {

  cart: Product[] = [];

  constructor(private router: Router) { }

  ngOnInit(): void {
    // Load cart from localStorage
    const data = localStorage.getItem('cartProducts');
    if (data) {
      this.cart = JSON.parse(data);
    }
  }

  removeFromCart(index: number) {
    this.cart.splice(index, 1); // remove the one user clicked
    localStorage.setItem('cartProducts', JSON.stringify(this.cart));
    alert('Item removed from cart!');
  }


  proceedToPayment() {
    // Pass cart data to payment page using state
    this.router.navigate(['/payment'], { state: { cart: this.cart } });
  }

  clearCart() {
    localStorage.removeItem('cartProducts');
    this.cart = [];
    alert('Cart cleared!');
  }
}