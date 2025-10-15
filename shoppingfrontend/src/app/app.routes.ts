import { Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { RegisterComponent } from './register/register.component';
import { LoginComponent } from './login/login.component';
import { WomenComponent } from './women/women.component';
import { MenComponent } from './men/men.component';
import { KidsComponent } from './kids/kids.component';
import { Adminlogin } from './models/adminlogin';
import { AdminloginComponent } from './adminlogin/adminlogin.component';
import { AddproductComponent } from './addproduct/addproduct.component';
import { CartComponent } from './cart/cart.component';
import { ViewregisterComponent } from './viewregister/viewregister.component';
import { UpdateproductComponent } from './updateproduct/updateproduct.component';
import { MyorderComponent } from './myorder/myorder.component';
import { ViewproductComponent } from './viewproduct/viewproduct.component';

export const routes: Routes = [
    { path: '', component: HomeComponent },
    { path: 'register', component: RegisterComponent },
    { path: 'login', component: LoginComponent },
    { path: 'women', component: WomenComponent },
    { path: 'men', component: MenComponent },
    { path: 'kids', component: KidsComponent },
    { path: 'adminlogin', component: AdminloginComponent },
    { path: 'addproduct', component: AddproductComponent },
    { path: 'cart', component: CartComponent },
    { path: 'viewreg', component: ViewregisterComponent },
    { path: 'upproduct/:pid', component: UpdateproductComponent },
    { path: 'productorder', component: MyorderComponent },
     { path: 'viewpro', component: ViewproductComponent }




];
