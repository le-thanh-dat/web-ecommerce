package com.webecommerce.web.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class OrderDetail {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;
	//quan hệ n-1 bảng orderRequest
	@ManyToOne
	@JoinColumn(name = "idrequest", nullable = false)
	private OrderRequest idrequest;
	//liên kết n - 1 với product
	@ManyToOne
	private Product idproduct;
	
	private int quantity;
	private double price;

	//getters and setter
	
	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}


	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}
