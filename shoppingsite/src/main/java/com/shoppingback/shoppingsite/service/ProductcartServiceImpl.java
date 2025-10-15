package com.shoppingback.shoppingsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.shoppingback.shoppingsite.exception.ResourceNotFoundException;
import com.shoppingback.shoppingsite.model.Adminlogin;
import com.shoppingback.shoppingsite.model.Productcart;
import com.shoppingback.shoppingsite.model.Register;
import com.shoppingback.shoppingsite.repository.ProductcartRepository;
@Service
public class ProductcartServiceImpl  implements ProductcartService {
	@Autowired
	@Qualifier("cartRepo")
	private ProductcartRepository cartRepo;
	@Override
	public Productcart insert(Productcart r) {
		// TODO Auto-generated method stub
		return cartRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Productcart re=cartRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		cartRepo.deleteById(id);
		
	}

	@Override
	public Productcart search(int id) {
		Productcart re=cartRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		return re;
	}

	@Override
	public Productcart update(int id, Productcart r) {
		Productcart re=cartRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		re.setPname(r.getPname());
		re.setAmt(r.getAmt());
		re.setPrice(r.getPrice());
		re.setEmail(re.getEmail());
		return cartRepo.save(re);
	}

	@Override
	public List<Productcart> getAll() {
		return cartRepo.findAll();
	}

	@Override
	public List<Productcart> searchByEmail(String email) {
		// TODO Auto-generated method stub
		return cartRepo.findAllByEmail(email);
	}

}
