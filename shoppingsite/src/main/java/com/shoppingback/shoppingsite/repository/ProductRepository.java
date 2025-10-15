package com.shoppingback.shoppingsite.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shoppingback.shoppingsite.model.Product;

@Repository
@Qualifier("proRepo")
public interface ProductRepository extends JpaRepository<Product,Integer>{
List<Product> findAllByCategory(String category);
}
