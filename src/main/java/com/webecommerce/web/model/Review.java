package com.webecommerce.web.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Review {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;

	//khóa ngoại tham chiếu từ bảng user
	@ManyToOne
	@JoinColumn(name = "iduser", nullable = false)
	private User iduser;
	
	//khóa ngoại liên kết từ bảng product
	@ManyToOne
	@JoinColumn(name = "idproduct", nullable = false)
	private Product idproduct;
	
	private String content;
	private int evaluate;
	private String Date;
	
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public Product getIdproduct() {
		return idproduct;
	}
	public void setIdproduct(Product idproduct) {
		this.idproduct = idproduct;
	}
	public User getIduser() {
		return iduser;
	}
	public void setIduser(User iduser) {
		this.iduser = iduser;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public int getEvaluate() {
		return evaluate;
	}
	public void setEvaluate(int evaluate) {
		this.evaluate = evaluate;
	}
	public String getDate() {
		return Date;
	}
	public void setDate(String date) {
		Date = date;
	}


}
