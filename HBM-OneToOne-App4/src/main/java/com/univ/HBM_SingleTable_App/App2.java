package com.univ.HBM_SingleTable_App;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.univ.entities.Account;
import com.univ.entities.Customer;


public class App2 
{
    public static void main( String[] args )
    {
    	Configuration cfg = new Configuration();
    	cfg.configure("hbm.cfg.xml");
    	SessionFactory sf = cfg.buildSessionFactory();
    	Session session = sf.openSession();
    	Transaction tnx = session.beginTransaction();
    	
    	Customer c = new Customer(102,"Meena","Mall Road");
    	Customer c1 = new Customer(103,"Soham","Mera Road");
    	Customer c2 = new Customer(104,"Dipesh","Gandhi Road");
    	Account a = new Account(2345,28000);
    	Account a1 = new Account(3456,30000);
    	Account a2 = new Account(4567,35000);
//    	Account a1 = session.get(Account.class, 1234);
//    	
    	c.setAcc(a);
    	c1.setAcc(a1);
    	c2.setAcc(a2);
    	
    	
    	session.save(c);
    	session.save(c1);
    	session.save(c2);
    	session.save(a);
    	session.save(a1);
    	session.save(a2);
    	tnx.commit();
    	session.close();
    	sf.close();
    }
}
