package com.shoppingback.shoppingsite.service;

import java.util.List;

import com.shoppingback.shoppingsite.model.Productorder;



public interface ProductorderService {
	Productorder insert(Productorder r);
	void delete(int id);
	Productorder search(int id);
	Productorder update(int id,Productorder r);
	List<Productorder> getAll();
	List<Productorder> searchByEmail(String email);
}
