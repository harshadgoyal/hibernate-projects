package com.univ.entities;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "cust")
 public class Customer {
	@Id
	private int id;
	private String name;
	private String address;
	@ManyToMany
    @JoinTable(name = "cust_accts" , joinColumns = {@JoinColumn(name="id")},inverseJoinColumns = {@JoinColumn(name="AcNo")})
	private Set<Account> accts = new HashSet<Account>();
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Set<Account> getAccts() {
		return accts;
	}
	public void setAccts(Set<Account> accts) {
		this.accts = accts;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", address=" + address + ", accts=" + accts + "]";
	}
	
	
	
	

}
