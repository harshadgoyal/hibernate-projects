package com.univ.HBM_SingleTable_App;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.univ.entities.Account;
import com.univ.entities.Customer;
import com.univ.entities.Loan;

public class App3 
{
    public static void main( String[] args )
    {
    	Configuration cfg = new Configuration();
    	cfg.configure("hbm.cfg.xml");
    	SessionFactory sf = cfg.buildSessionFactory();
    	Session session = sf.openSession();
    	Transaction tnx = session.beginTransaction();
    	
    	Query q = session.createQuery("from Customer");
    	List<Customer> lst = q.getResultList();
    	for (Customer cust : lst) {
			System.out.println(cust.getId()+"\t"+cust.getName()+"\t"+cust.getAdd());
		}
    	tnx.commit();
    	session.close();
    	sf.close();
    }
}
