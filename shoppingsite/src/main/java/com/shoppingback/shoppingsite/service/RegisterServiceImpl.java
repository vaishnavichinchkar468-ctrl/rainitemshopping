package com.shoppingback.shoppingsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.shoppingback.shoppingsite.exception.ResourceNotFoundException;
import com.shoppingback.shoppingsite.model.Register;
import com.shoppingback.shoppingsite.repository.RegisterRepository;

@Service
public class RegisterServiceImpl implements RegisterService{
	@Autowired
	@Qualifier("regRepo")
	private RegisterRepository regRepo;
	@Override
	public Register insert(Register r) {
		
		return regRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Register re=regRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		regRepo.deleteById(id);
		
	}

	@Override
	public Register search(int id) {
		Register re=regRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		return re;
	}

	@Override
	public Register update(int id, Register r) {
		Register re=regRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id "+id));
		re.setName(r.getName());
		re.setMobile(r.getMobile());
		re.setGender(r.getGender());
		re.setEmail(r.getEmail());
		re.setCity(r.getCity());
		re.setPincode(r.getPincode());
		re.setState(r.getState());
		re.setAddress(r.getAddress());
		return regRepo.save(re);
	}

	@Override
	public List<Register> getAll() {
		// TODO Auto-generated method stub
		return regRepo.findAll();
	}

	@Override
	public List<Register> login(String email, String password) {
		// TODO Auto-generated method stub
		return regRepo.findAllByEmailAndPassword(email, password);
	}

	@Override
	public Register searchByEmail(String email) {
		// TODO Auto-generated method stub
		return regRepo.findByEmail(email);
	}

}
