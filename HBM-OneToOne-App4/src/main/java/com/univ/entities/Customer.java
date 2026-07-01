package com.univ.entities;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "cust")
 public class Customer {
	@Id
	private int id;
	private String name;
	private String address;
	@OneToOne
	@JoinColumn(name ="AccNo",unique = true)
	private Account A;
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Customer(int id, String name, String address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAdd() {
		return address;
	}
	public void setAdd(String address) {
		this.address = address;
	}
	
	public Account getAcc() {
		return A;
	}
	public void setAcc(Account A) {
		this.A = A;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", add=" + address + "]";
	}
	
	

}
