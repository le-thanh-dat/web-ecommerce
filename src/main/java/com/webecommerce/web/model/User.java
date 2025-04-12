package com.webecommerce.web.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;

	private String name;

	@Column(nullable = false)
	private String email;

	private int Sdt;

	private String Address;

	private String role = "USER";

	private String password;

	@OneToMany(mappedBy = "iduser",cascade = CascadeType.ALL)
	private List<OrderRequest> order;
	@OneToMany(mappedBy = "iduser",cascade = CascadeType.ALL)
	private List<Cart> cart;
	@OneToMany(mappedBy = "iduser",cascade = CascadeType.ALL)
	private List<Review> review;
	
	//getters and setters
	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getSdt() {
		return Sdt;
	}

	public void setSdt(int sdt) {
		Sdt = sdt;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<OrderRequest> getOrder() {
		return order;
	}

	public void setOrder(List<OrderRequest> order) {
		this.order = order;
	}

	public List<Cart> getCarts() {
		return cart;
	}

	public void setCarts(List<Cart> carts) {
		this.cart = carts;
	}

	public List<Review> getReview() {
		return review;
	}

	public void setReview(List<Review> review) {
		this.review = review;
	}
	
	


}
