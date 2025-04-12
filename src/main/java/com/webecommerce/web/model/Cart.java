package com.webecommerce.web.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Cart {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;
	//khóa ngoại tham chiếu từ bảng user
	@ManyToOne
    @JoinColumn(name = "iduser", nullable = false)
    private User iduser;
	
	private String status = "Chưa thanh toán";
	
	@OneToMany(mappedBy = "idcart", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CartItem> cartItems;
	
	@OneToOne(mappedBy = "idcart")
	private OrderRequest orderRequest;
	
	//getter and setter
	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}
	public User getIDuser() {
		return iduser;
	}

	public void setIDuser(User iDuser) {
		iduser = iDuser;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<CartItem> getCartItems() {
		return cartItems;
	}

	public void setCartItems(List<CartItem> cartItems) {
		this.cartItems = cartItems;
	}
	
	
	
}
