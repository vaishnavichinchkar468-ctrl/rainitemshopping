package com.shoppingback.shoppingsite.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shoppingback.shoppingsite.model.Productcart;
import com.shoppingback.shoppingsite.model.Register;

import jakarta.persistence.Entity;

@Repository
@Qualifier("cartRepo")

public interface ProductcartRepository extends JpaRepository<Productcart,Integer>{
	List<Productcart>findAllByEmail(String email);
}
