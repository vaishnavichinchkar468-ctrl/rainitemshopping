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

import com.shoppingback.shoppingsite.model.Productcart;
import com.shoppingback.shoppingsite.model.Register;
import com.shoppingback.shoppingsite.service.ProductcartService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class ProductcartController {
	@Autowired
	private ProductcartService rs;
	@GetMapping("/productcart")
	public List<Productcart> getallemps()
	{
		List<Productcart> ls=rs.getAll();
		return ls;
	}																				
	@PostMapping("/productcart")
	public ResponseEntity<Productcart> addem(@Valid @RequestBody Productcart e)
	{
		Productcart em=rs.insert(e);
		return new ResponseEntity<Productcart>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/productcart/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		rs.delete(id);
		return new ResponseEntity<Void> (HttpStatus.NO_CONTENT);
	}
	@PutMapping("/productcart/{id}")
    public ResponseEntity<Productcart> update(@PathVariable("id") int id, @Valid @RequestBody Productcart emp) {
    	Productcart em = rs.update(id, emp);
        return new ResponseEntity<Productcart>(em, HttpStatus.OK);
    }
	@GetMapping("/productcart/{id}")
	public ResponseEntity<Productcart> search(@PathVariable("id") int id)
	{
		Productcart em=rs.search(id);
		return new ResponseEntity<Productcart> (em,HttpStatus.OK);
	}
	@GetMapping("/productcartem/{email}")
	public ResponseEntity<List<Productcart>>searchByEmail(@PathVariable("email") String email)
	{
		List<Productcart> em=rs.searchByEmail(email);
		return new ResponseEntity<List<Productcart>>(em,HttpStatus.OK);
	}


}
