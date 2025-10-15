import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Product } from '../models/product';
import serverurl from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  addProduct(prod: Product) {
    throw new Error('Method not implemented.');
  }

   constructor(private http:HttpClient) { }

  getallemps():Observable<Product[]>
  {
    return this.http.get<Product[]>(serverurl+"/product")
  }

  addem(ad:Product):Observable<Product>
  {
    return this.http.post<Product>(serverurl+"/product",ad)
  }

  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/product/"+id)
  }

  update(id:any,ad:Product):Observable<Product>
  {
    return this.http.put<Product>(serverurl+"/product/"+id,ad)
  }

  search(id:any):Observable<Product>
  {
    return this.http.get<Product>(serverurl+"/product/"+id)
  }

  findallbycategory(cat:any):Observable<Product[]>
  {
    return this.http.get<Product[]>(serverurl+"/product"+cat)
  }

}
