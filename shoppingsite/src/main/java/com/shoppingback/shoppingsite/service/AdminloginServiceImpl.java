package com.shoppingback.shoppingsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.shoppingback.shoppingsite.exception.ResourceNotFoundException;
import com.shoppingback.shoppingsite.model.Adminlogin;
import com.shoppingback.shoppingsite.model.Productcart;
import com.shoppingback.shoppingsite.model.Register;
import com.shoppingback.shoppingsite.repository.AdminloginRepository;
@Service
public class AdminloginServiceImpl implements AdminloginService{
	@Autowired
	@Qualifier("adminRepo")
	private AdminloginRepository adminRepo;
	@Override
	public Adminlogin insert(Adminlogin r) {
		// TODO Auto-generated method stub
		return adminRepo.save(r);
	}

	@Override
	public void delete(int aid) {
		Adminlogin re=adminRepo.findById(aid).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+aid));
		adminRepo.deleteById(aid);		
	}

	@Override
	public Adminlogin search(int aid) {
		Adminlogin re=adminRepo.findById(aid).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+aid));
		return re;
	}

	@Override
	public Adminlogin update(int aid, Adminlogin r) {
		Adminlogin re=adminRepo.findById(aid).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+aid));
        re.setEmailid(r.getEmailid());
        re.setPassword(r.getPassword());
        return adminRepo.save(re);
	}

	@Override
	public List<Adminlogin> getAll() {
		return adminRepo.findAll();
		
	}

	@Override
	public List<Adminlogin> login(String emailid, String password) {
		// TODO Auto-generated method stub
		return adminRepo.findAllByEmailidAndPassword(emailid, password);
	}

}
