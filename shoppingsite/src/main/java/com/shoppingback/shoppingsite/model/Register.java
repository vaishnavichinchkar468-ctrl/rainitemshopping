package com.shoppingback.shoppingsite.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.persistence.*;


@Entity
public class Register {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int regid;
	@NotBlank(message="Name must be not blank")
	@Pattern(regexp="^[a-zA-z\s]+$",message="Name must contain alphabets")
	private String name;
	@NotBlank(message="Address must be not blank")
	private String address;
	@NotBlank(message="Mobile must be not blank")
	@Pattern(regexp="^[6-9][0-9]{9}$",message="Invalid mobile")
	private String mobile;
	@NotBlank(message="Gender must be not blank")
	private String gender;
	@NotBlank(message="city must be not blank")
	private String city;
	@NotBlank(message="city must be not blank")
	private String state;
	@NotBlank(message="Pincode must be not blank")
	@Pattern(regexp="^[1-9][0-9]{5}$",message="Invalid pincode")
	private String pincode;
	@NotBlank(message="Email must be not blank")
	@Email(message="Invalid email")
	private String email;
	@NotBlank(message="Password must be not blank")
	@Pattern(regexp="^[a-zA-Z0-9!@#$%^&*]{8,12}$",message="weak password")
	private String password;
	public int getRegid() {
		return regid;
	}
	public void setRegid(int regid) {
		this.regid = regid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	
}
