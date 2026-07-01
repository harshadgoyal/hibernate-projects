package com.univ.HBM_SingleTable_App;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.univ.entities.Account;
import com.univ.entities.Customer;


public class App 
{
    public static void main( String[] args )
    {
    	Configuration cfg = new Configuration();
    	cfg.configure("hbm.cfg.xml");
    	SessionFactory sf = cfg.buildSessionFactory();
    	Session session = sf.openSession();
    	Transaction tnx = session.beginTransaction();
    	
    	Customer c = new Customer(101,"Mahesh","Mall Road");
    	Customer c1 = new Customer(102,"Ramesh","Mera Road");
    	Customer c2 = new Customer(103,"Babu","Gandhi Road");
    	Account a = new Account(1234,25000);
    	Account a1 = new Account(2345,55000);
    	
//    	Account a1 = session.get(Account.class, 1234);
//    	
    	c.setAcct(a);
    	c1.setAcct(a1);
    	c2.setAcct(a);
    	
    	session.save(c);
    	session.save(c1);
    	session.save(c2);
    	session.save(a);
    	session.save(a1);
    	
    	tnx.commit();
    	session.close();
    	sf.close();
    }
}
