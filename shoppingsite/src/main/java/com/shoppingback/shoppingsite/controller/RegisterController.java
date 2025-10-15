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

import com.shoppingback.shoppingsite.model.Register;
import com.shoppingback.shoppingsite.service.RegisterService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class RegisterController {
	@Autowired
	private RegisterService rs;
	@GetMapping("/register")
	public List<Register> getallemps()
	{
		List<Register> ls=rs.getAll();
		return ls;
	}																				
	@PostMapping("/register")
	public ResponseEntity<Register> addem(@Valid @RequestBody Register e)
	{
		Register em=rs.insert(e);
		return new ResponseEntity<Register>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/register/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		rs.delete(id);
		return new ResponseEntity<Void> (HttpStatus.NO_CONTENT);
	}
	@PutMapping("/register/{id}")
    public ResponseEntity<Register> update(@PathVariable("id") int id, @Valid @RequestBody Register emp) {
    	Register em = rs.update(id, emp);
        return new ResponseEntity<Register>(em, HttpStatus.OK);
    }
	@GetMapping("/register/{id}")
	public ResponseEntity<Register> search(@PathVariable("id") int id)
	{
		Register em=rs.search(id);
		return new ResponseEntity<Register> (em,HttpStatus.OK);
	}
	@GetMapping("/register/{email}/{password}")
	public ResponseEntity<List<Register>> login(@PathVariable("email") String email,@PathVariable("password")String password)
	{
		List<Register> em=rs.login(email, password);
		return new ResponseEntity<List<Register>>(em,HttpStatus.OK);
	}
	@GetMapping("/registerem/{email}")
	public ResponseEntity<Register>searchbyemail(@PathVariable("email") String email)
	{
		Register em=rs.searchByEmail(email);
		return new ResponseEntity<Register>(em,HttpStatus.OK);
	}

}
