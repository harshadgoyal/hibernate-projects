package com.univ.entities;

import javax.persistence.Entity;

@Entity
public class Loan extends Customer {
	private int loanNo;
	private double borrow;
	public Loan() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Loan(int id, String name, String address,int loanNo,double borrow) {
		super(id, name, address);
		this.loanNo=loanNo;
		this.borrow=borrow;
		// TODO Auto-generated constructor stub
	}
	public int getLoanNo() {
		return loanNo;
	}
	public void setLoanNo(int loanNo) {
		this.loanNo = loanNo;
	}
	public double getBorrow() {
		return borrow;
	}
	public void setBorrow(double borrow) {
		this.borrow = borrow;
	}
	@Override
	public String toString() {
		return "Loan [loanNo=" + loanNo + ", borrow=" + borrow + "]";
	}
	
	
}
