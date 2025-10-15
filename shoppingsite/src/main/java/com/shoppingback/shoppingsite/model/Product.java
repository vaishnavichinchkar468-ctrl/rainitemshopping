package com.shoppingback.shoppingsite.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int pid;
	@NotBlank(message="Product name must not be blank")
	@Pattern(regexp="^[a-zA-Z\s]+$",message="Product name must contain alphabets")
	private String pname;
	@NotBlank(message="Category must not be blank")
	@Pattern(regexp="^[a-zA-Z\s]+$",message="category must contain alphabets")
	private String category;
	@NotNull(message="Quantity must not be blank")
	private double price;
	@NotNull(message="Quantity must not be blank")
	private int quantity; 
	@NotBlank(message="Image must not be blank")
	private String image;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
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
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}


}
