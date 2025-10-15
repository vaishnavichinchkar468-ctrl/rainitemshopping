package com.shoppingback.shoppingsite.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shoppingback.shoppingsite.model.Productcart;
import com.shoppingback.shoppingsite.model.Productorder;

@Repository
@Qualifier("ordRepo")
public interface ProductorderRepository extends JpaRepository<Productorder,Integer>{
	List<Productorder>findAllByEmail(String email);
}
