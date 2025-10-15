package com.shoppingback.shoppingsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.shoppingback.shoppingsite.exception.ResourceNotFoundException;
import com.shoppingback.shoppingsite.model.Adminlogin;
import com.shoppingback.shoppingsite.model.Productorder;
import com.shoppingback.shoppingsite.repository.ProductorderRepository;
@Service
public class ProductorderServiceImpl implements ProductorderService{
	@Autowired
	@Qualifier("ordRepo")
	private ProductorderRepository ordRepo;
	@Override
	public Productorder insert(Productorder r) {
		// TODO Auto-generated method stub
		return ordRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Productorder re=ordRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		ordRepo.deleteById(id);	
		
	}

	@Override
	public Productorder search(int id) {
		Productorder re=ordRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		return re;
	}

	@Override
	public Productorder update(int id, Productorder r) {
		Productorder re=ordRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		re.setAddress(r.getAddress());
		re.setCity(r.getCity());
		re.setEmail(r.getEmail());
		re.setImage(r.getImage());
		re.setMobile(r.getMobile());
		re.setPmethod(r.getPmethod());
		re.setPrice(r.getPrice());
		re.setQuantity(r.getQuantity());
        return ordRepo.save(re);
	}

	@Override
	public List<Productorder> getAll() {
		// TODO Auto-generated method stub
		return ordRepo.findAll();
	}

	@Override
	public List<Productorder> searchByEmail(String email) {
		// TODO Auto-generated method stub
		return ordRepo.findAllByEmail(email);
	}

}
