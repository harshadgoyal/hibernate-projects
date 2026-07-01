package com.univ.HBM_SingleTable_App;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.univ.entities.Account;
import com.univ.entities.Customer;
import com.univ.entities.Loan;

public class App 
{
    public static void main( String[] args )
    {
    	Configuration cfg = new Configuration();
    	cfg.configure("hbm.cfg.xml");
    	SessionFactory sf = cfg.buildSessionFactory();
    	Session session = sf.openSession();
    	Transaction tnx = session.beginTransaction();
    	Customer c = new Customer(104,"Aman","new city");
    	Account a = new Account(105,"Meeta","Sindh Colony",1234,25000);
    	Loan l = new Loan(106,"Riyansh","Modern Town", 4,200000);
    	session.save(c);
    	session.save(a);
    	session.save(l);
    	tnx.commit();
    	session.close();
    	sf.close();
    }
}
