package com.shoppingback.shoppingsite.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
public class Productcart {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int cartid;
	@NotBlank(message="Product name must not be blank")
	@Pattern(regexp="^[a-zA-Z\s]+$")
	private String pname;
	@NotNull(message="Quantity must not be blank")
	private double price;
	 @NotNull(message="Quantity must not be blank")
	private double amt;
	@NotBlank(message="Email must be not blank")
	@Email(message="Invalid email")
	private String email;
	public int getCartid() {
		return cartid;
	}
	public void setCartid(int cartid) {
		this.cartid = cartid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getAmt() {
		return amt;
	}
	public void setAmt(double amt) {
		this.amt = amt;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	
}
