package com.univ.entities;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "acc")
public class Account {
	@Id
	private int AcNo;
	private double bal;
	@ManyToMany(mappedBy = "accts")
	private Set<Customer> cust = new HashSet<Customer>();
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Account(int AcNo,double bal) {
		super();
		this.AcNo = AcNo;
		this.bal =bal;
		// TODO Auto-generated constructor stub
	}
	public int getAcNo() {
		return AcNo;
	}
	public void setAcNo(int acNo) {
		AcNo = acNo;
	}
	public double getBal() {
		return bal;
	}
	public Set<Customer> getCust() {
		return cust;
	}
	public void setCust(Set<Customer> cust) {
		this.cust = cust;
	}
	public void setBal(double bal) {
		this.bal = bal;
	}
	@Override
	public String toString() {
		return "Account [AcNo=" + AcNo + ", bal=" + bal + ", cust=" + cust + "]";
	}
	
}
