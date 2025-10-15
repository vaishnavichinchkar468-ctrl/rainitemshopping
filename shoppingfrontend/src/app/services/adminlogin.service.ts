import { Injectable } from '@angular/core';
import serverurl from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Adminlogin } from '../models/adminlogin';

@Injectable({
  providedIn: 'root'
})
export class AdminloginService {
  submitdata(emailid: string, password: string) {
    throw new Error('Method not implemented.');
  }

  constructor(private http:HttpClient) { }

  getallemps():Observable<Adminlogin[]>
  {
    return this.http.get<Adminlogin[]>(serverurl+"/adminlogin")
  }

  addem(ad:Adminlogin):Observable<Adminlogin>
  {
    return this.http.post<Adminlogin>(serverurl+"/adminlogin",ad)
  }

  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/adminlogin/"+id)
  }

  update(id:any,ad:Adminlogin):Observable<Adminlogin>
  {
    return this.http.put<Adminlogin>(serverurl+"/adminlogin/"+id,ad)
  }

  search(id:any):Observable<Adminlogin>
  {
    return this.http.get<Adminlogin>(serverurl+"/adminlogin/"+id)
  }

  login(em:any,ps:any):Observable<Adminlogin[]>
  {
    return this.http.get<Adminlogin[]>(serverurl+"/adminlogin/"+em+"/"+ps)
  }
}
