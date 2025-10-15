package com.shoppingback.shoppingsite.service;

import java.util.List;

import com.shoppingback.shoppingsite.model.Productcart;



public interface ProductcartService {
	Productcart insert(Productcart r);
	void delete(int id);
	Productcart search(int id);
	Productcart update(int id,Productcart r);
	List<Productcart> getAll();
	List<Productcart> searchByEmail(String email);
}
