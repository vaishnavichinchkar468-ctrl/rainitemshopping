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

import com.shoppingback.shoppingsite.model.Productorder;
import com.shoppingback.shoppingsite.service.ProductorderService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class ProductorderController {
	@Autowired
	private ProductorderService rs;
	@GetMapping("/productorder")
	public List<Productorder> getallemps()
	{
		List<Productorder> ls=rs.getAll();
		return ls;
	}																				
	@PostMapping("/productorder")
	public ResponseEntity<Productorder> addem(@Valid @RequestBody Productorder e)
	{
		Productorder em=rs.insert(e);
		return new ResponseEntity<Productorder>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/productorder/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		rs.delete(id);
		return new ResponseEntity<Void> (HttpStatus.NO_CONTENT);
	}
	@PutMapping("/productorder/{id}")
    public ResponseEntity<Productorder> update(@PathVariable("id") int id, @Valid @RequestBody Productorder emp) 
	{
    	Productorder em = rs.update(id, emp);
        return new ResponseEntity<Productorder>(em, HttpStatus.OK);
    }
	@GetMapping("/productorder/{id}")
	public ResponseEntity<Productorder> search(@PathVariable("id") int id)
	{
		Productorder em=rs.search(id);
		return new ResponseEntity<Productorder> (em,HttpStatus.OK);
	}
	@GetMapping("/productorder/{email}")
	public ResponseEntity<List<Productorder>>searchByEmail(@PathVariable("email") String email)
	{
		List<Productorder> em=rs.searchByEmail(email);
		return new ResponseEntity<List<Productorder>>(em,HttpStatus.OK);
	}
	


}
