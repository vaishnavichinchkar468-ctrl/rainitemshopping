import { Component, OnInit } from '@angular/core';
import { Product } from '../models/product';
import { ProductService } from '../services/product.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-items',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './items.component.html',
  styleUrl: './items.component.css'
})
export class ItemsComponent implements OnInit{
parr:Product[]=[]
email = localStorage.getItem('email');

constructor(private ps:ProductService)
{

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
