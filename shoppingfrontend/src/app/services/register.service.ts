import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Register } from '../models/register';
import serverurl from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class RegisterService {

 constructor(private http:HttpClient) { }

  getallemps():Observable<Register[]>
  {
    return this.http.get<Register[]>(serverurl+"/register")
  }

  addem(ad:Register):Observable<Register>
  {
    return this.http.post<Register>(serverurl+"/register",ad)
  }

  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/register/"+id)
  }

  update(id:any,ad:Register):Observable<Register>
  {
    return this.http.put<Register>(serverurl+"/register/"+id,ad)
  }

  search(id:any):Observable<Register>
  {
    return this.http.get<Register>(serverurl+"/register/"+id)
  }

  login(em:any,ps:any):Observable<Register[]>
  {
    return this.http.get<Register[]>(serverurl+"/register/"+em+"/"+ps)
  }

  searchbyemail(em:any):Observable<Register>
  {
    return this.http.get<Register>(serverurl+"/registerem/"+em)
  }
}
