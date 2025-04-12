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
import jakarta.persistence.OneToOne;

@Entity
public class OrderRequest {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;
	//khóa ngoại từ bảng user
	@ManyToOne
	@JoinColumn(name = "iduser", nullable = false)
	private User iduser;
	
	//1-1 từ bảng cart
	@OneToOne
	@JoinColumn(nullable = false)
	private Cart idcart;
	
	//1-n bảng oderdetail
	@OneToMany(mappedBy = "idrequest",cascade = CascadeType.ALL)
	private List<OrderDetail> oderdetail;
	
	private String date;
	
	private Double total;
	
	private String status;

	//getters and setters
	
	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}
	public User getIduser() {
		return iduser;
	}

	public void setIduser(User iduser) {
		this.iduser = iduser;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
}
