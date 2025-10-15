package com.shoppingback.shoppingsite.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
public class Productorder {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int pid;
	@NotBlank(message="image must not be blank")
	private String image;
	@NotBlank(message="image must not be blank")
	private String address;
	@NotBlank(message="City must be not blank")
	private String city;
	@NotBlank(message="Mobile must be not blank")
	@Pattern(regexp="^[6-9][0-9]{9}$")
	private String mobile;
	@NotNull(message="Quantity must not be blank")
	private double price;
	@NotNull(message="Quantity must not be blank")
	private int quantity;
	@NotBlank(message="Payment method must not be blank")
	private String pmethod;
	@NotBlank(message="Email must be not blank")
	@Email(message="Invalid email")
	private String email;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getPmethod() {
		return pmethod;
	}
	public void setPmethod(String pmethod) {
		this.pmethod = pmethod;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

}
