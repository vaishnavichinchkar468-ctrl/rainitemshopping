package com.shoppingback.shoppingsite.service;

import java.util.List;

import com.shoppingback.shoppingsite.model.Adminlogin;
import com.shoppingback.shoppingsite.model.Register;



public interface AdminloginService {
	Adminlogin insert(Adminlogin r);
	void delete(int aid);
	Adminlogin search(int aid);
	Adminlogin update(int aid,Adminlogin r);
	List<Adminlogin> getAll();
	List<Adminlogin>login(String emailid,String password);
}
