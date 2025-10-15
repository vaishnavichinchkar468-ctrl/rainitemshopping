package com.shoppingback.shoppingsite.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shoppingback.shoppingsite.model.Adminlogin;

@Repository
@Qualifier("adminRepo")
public interface AdminloginRepository extends JpaRepository<Adminlogin,Integer>{
	List<Adminlogin>findAllByEmailidAndPassword(String emailid, String password);
}
