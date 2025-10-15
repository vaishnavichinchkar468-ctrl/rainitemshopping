package com.shoppingback.shoppingsite.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shoppingback.shoppingsite.model.Product;
import com.shoppingback.shoppingsite.model.Register;
import com.shoppingback.shoppingsite.service.ProductService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class ProductController {
	@Autowired
	private ProductService rs;
	@GetMapping("/product")
	public List<Product> getallemps()
	{
		List<Product> ls=rs.getAll();
		return ls;
	}																				
	@PostMapping("/product")
	public ResponseEntity<Product> addem(@Valid @RequestBody Product e)
	{
		Product em=rs.insert(e);
		return new ResponseEntity<Product>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/product/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		rs.delete(id);
		return new ResponseEntity<Void> (HttpStatus.NO_CONTENT);
	}
	@PutMapping("/product/{id}")
    public ResponseEntity<Product> update(@PathVariable("id") int id, @Valid @RequestBody Product emp) {
    	Product em = rs.update(id, emp);
        return new ResponseEntity<Product>(em, HttpStatus.OK);
    }
	@GetMapping("/product/{id}")
	public ResponseEntity<Product> search(@PathVariable("id") int id)
	{
		Product em=rs.search(id);
		return new ResponseEntity<Product> (em,HttpStatus.OK);
	}
	@GetMapping("/product/{categery}")
	public ResponseEntity<List<Product>> findallbycategory(@PathVariable("categery") String categery)
	{
		List<Product> em=rs.findallbycategery(categery);
		return new ResponseEntity<List<Product>>(em,HttpStatus.OK);
	}
	

}
