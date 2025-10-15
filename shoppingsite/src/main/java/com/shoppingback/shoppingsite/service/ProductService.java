package com.shoppingback.shoppingsite.service;

import java.util.List;

import com.shoppingback.shoppingsite.model.Product;


public interface ProductService {
	Product insert(Product r);
	void delete(int id);
	Product search(int id);
	Product update(int id,Product r);
	List<Product> getAll();
	List<Product> findallbycategery(String category);
}