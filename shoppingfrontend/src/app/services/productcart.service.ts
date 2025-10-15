import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Productcart } from '../models/productcart';
import serverurl from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class ProductcartService {

  constructor(private http:HttpClient) { }

  getallemps():Observable<Productcart[]>
  {
    return this.http.get<Productcart[]>(serverurl+"/productcart")
  }

  addem(ad:Productcart):Observable<Productcart>
  {
    return this.http.post<Productcart>(serverurl+"/productcart",ad)
  }

  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/productcart/"+id)
  }

  update(id:any,ad:Productcart):Observable<Productcart>
  {
    return this.http.put<Productcart>(serverurl+"/productcart/"+id,ad)
  }

  search(id:any):Observable<Productcart>
  {
    return this.http.get<Productcart>(serverurl+"/productcart/"+id)
  }

  searchbyemail(em:any):Observable<Productcart>
  {
    return this.http.get<Productcart>(serverurl+"/productcartem/"+em)
  }
}
