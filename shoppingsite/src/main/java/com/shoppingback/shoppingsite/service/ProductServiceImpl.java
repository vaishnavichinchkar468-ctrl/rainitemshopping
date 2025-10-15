package com.shoppingback.shoppingsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.shoppingback.shoppingsite.exception.ResourceNotFoundException;
import com.shoppingback.shoppingsite.model.Product;
import com.shoppingback.shoppingsite.repository.ProductRepository;
@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
	@Qualifier("proRepo")
	private ProductRepository proRepo;
	@Override
	public Product insert(Product r) {
		// TODO Auto-generated method stub
		return proRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Product re=proRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		proRepo.deleteById(id);
		
	}

	@Override
	public Product search(int id) {
		Product re=proRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		return re;
	}

	@Override
	public Product update(int id, Product r) {
		Product re=proRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		re.setCategory(r.getCategory());
		re.setImage(r.getImage());
		re.setPname(r.getPname());
		re.setPrice(r.getPrice());
		re.setQuantity(r.getQuantity());
		return proRepo.save(re);
	}

	@Override
	public List<Product> getAll() {
		// TODO Auto-generated method stub
		return proRepo.findAll();
	}

	@Override
	public List<Product> findallbycategery(String category) {
		// TODO Auto-generated method stub
		return proRepo.findAllByCategory(category);
	}

}
