package com.assign.entities;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Account {
	@Id
	private int accNo;
	private String custName;
	private double balance;
	private String accType;
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Account(int accNo, String custName, double balance, String accType) {
		super();
		this.accNo = accNo;
		this.custName = custName;
		this.balance = balance;
		this.accType = accType;
	}
	public int getAccNo() {
		return accNo;
	}
	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAccType() {
		return accType;
	}
	public void setAccType(String accType) {
		this.accType = accType;
	}
	@Override
	public String toString() {
		return "Account [accNo=" + accNo + ", custName=" + custName + ", balance=" + balance + ", accType=" + accType
				+ "]";
	}
	
}
