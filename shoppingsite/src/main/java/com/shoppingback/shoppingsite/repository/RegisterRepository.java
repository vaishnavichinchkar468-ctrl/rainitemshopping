package com.shoppingback.shoppingsite.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shoppingback.shoppingsite.model.Productcart;
import com.shoppingback.shoppingsite.model.Register;

@Repository
@Qualifier("regRepo")
public interface RegisterRepository extends JpaRepository<Register,Integer>{
	List<Register>findAllByEmailAndPassword(String email, String password);
	Register findByEmail(String email);
}
