import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Productorder } from '../models/productorder';
import serverurl from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class ProductorderService {

 constructor(private http:HttpClient) { }

  getallemps():Observable<Productorder[]>
  {
    return this.http.get<Productorder[]>(serverurl+"/productorder")
  }

  addem(ad:Productorder):Observable<Productorder>
  {
    return this.http.post<Productorder>(serverurl+"/productorder",ad)
  }

  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/productorder/"+id)
  }

  update(id:any,ad:Productorder):Observable<Productorder>
  {
    return this.http.put<Productorder>(serverurl+"/productorder/"+id,ad)
  }

  search(id:any):Observable<Productorder>
  {
    return this.http.get<Productorder>(serverurl+"/productorder/"+id)
  }

  searchbyemail(em:any):Observable<Productorder>
  {
    return this.http.get<Productorder>(serverurl+"/productorder/"+em)
  }
}
