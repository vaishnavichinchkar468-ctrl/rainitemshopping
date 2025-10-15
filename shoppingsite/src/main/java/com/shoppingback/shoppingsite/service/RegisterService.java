package com.shoppingback.shoppingsite.service;

import java.util.List;

import com.shoppingback.shoppingsite.model.Register;

public interface RegisterService {
	Register insert(Register r);
	void delete(int id);
	Register search(int id);
	Register update(int id,Register r);
	List<Register> getAll();
	List<Register>login(String email,String password);
	Register searchByEmail (String email);
}
