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

import com.shoppingback.shoppingsite.model.Adminlogin;
import com.shoppingback.shoppingsite.model.Register;
import com.shoppingback.shoppingsite.service.AdminloginService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class AdminloginController {
	@Autowired
	private AdminloginService rs;
	@GetMapping("/adminlogin")
	public List<Adminlogin> getallemps()
	{
		List<Adminlogin> ls=rs.getAll();
		return ls;
	}																				
	@PostMapping("/adminlogin")
	public ResponseEntity<Adminlogin> addem(@Valid @RequestBody Adminlogin e)
	{
		Adminlogin em=rs.insert(e);
		return new ResponseEntity<Adminlogin>(em,HttpStatus.CREATED);
	}
	@DeleteMapping("/adminlogin/{aid}")
	public ResponseEntity<Void> del(@PathVariable("aid") int aid)
	{
		rs.delete(aid);
		return new ResponseEntity<Void> (HttpStatus.NO_CONTENT);
	}
	@PutMapping("/adminlogin/{aid}")
    public ResponseEntity<Adminlogin> update(@PathVariable("aid") int aid, @Valid @RequestBody Adminlogin emp) {
		Adminlogin em = rs.update(aid, emp);
        return new ResponseEntity<Adminlogin>(em, HttpStatus.OK);
    }
	@GetMapping("/adminlogin/{aid}")
	public ResponseEntity<Adminlogin> search(@PathVariable("aid") int aid)
	{
		Adminlogin em=rs.search(aid);
		return new ResponseEntity<Adminlogin> (em,HttpStatus.OK);
	}
	@GetMapping("/adminlogin/{emailid}/{password}")
	public ResponseEntity<List<Adminlogin>> login(@PathVariable("emailid") String emailid,@PathVariable("password") String password)
	{
		List<Adminlogin> em=rs.login(emailid, password);
		return new ResponseEntity<List<Adminlogin>>(em,HttpStatus.OK);
	}
	
}
