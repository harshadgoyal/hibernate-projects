package com.univ.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "acc")
public class Account extends Customer {
	private int AcNo;
	private double bal;
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Account(int id, String name, String address, int AcNo,double bal) {
		super(id, name, address);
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
	public void setBal(int bal) {
		this.bal = bal;
	}
	@Override
	public String toString() {
		return "Account [AcNo=" + AcNo + ", bal=" + bal + "]";
	}

}
