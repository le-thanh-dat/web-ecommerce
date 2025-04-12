package com.webecommerce.web.model;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class CartItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;
	//khóa ngoại tham chiếu từ bảng cart
	@ManyToOne
	@JoinColumn(name = "idcart", nullable = false)
	private Cart idcart;

	@Column(nullable = false)
	private int IDproduct;

	private int quantity = 1;
	//quan hệ N_N cartitem với Product
	@ManyToMany
    @JoinTable(
        name = "cartitem_product",
        joinColumns = @JoinColumn(name = "cartitem_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<Product> products;

	// Getters and Setters
	
	
	public int getID() {
		return ID;
	}

	public Cart getIdcart() {
		return idcart;
	}

	public void setIdcart(Cart idcart) {
		this.idcart = idcart;
	}

	public Set<Product> getProducts() {
		return products;
	}

	public void setProducts(Set<Product> products) {
		this.products = products;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public int getIDproduct() {
		return IDproduct;
	}

	public void setIDproduct(int iDproduct) {
		IDproduct = iDproduct;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	
	

}
