package com.webecommerce.web.model;

import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false)
	private String name;

	private String description;

	private double price;

	private int quantity;

	private String image;
	//quan hệ giữa bảng product với oderdetail(1-n)
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "idproduct")
	
	//quan hệ giữa bảng product với category (n-1)
	@ManyToOne
	@JoinColumn(name = "idcategory", nullable = false) // Chỉ định khóa ngoại trực tiếp
	private Category idcategory;

	//quan hệ N-N (product với cartitem)
	@ManyToMany(mappedBy = "products")
	private Set<CartItem> cartItems;
	
	//liên kết product với rewview(1-n)
	@OneToMany(mappedBy = "idproduct")
	private List<Review> review;
	
	

	//getters and setters
	public int getID() {
		return id;
	}

	public void setID(int iD) {
		id = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public Category getIdcategory() {
		return idcategory;
	}

	public void setIdcategory(Category idcategory) {
		this.idcategory = idcategory;
	}

	public Set<CartItem> getCartItems() {
		return cartItems;
	}

	public void setCartItems(Set<CartItem> cartItems) {
		this.cartItems = cartItems;
	}

	public List<Review> getReview() {
		return review;
	}

	public void setReview(List<Review> review) {
		this.review = review;
	}

	


}
