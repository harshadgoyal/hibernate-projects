package com.univ.HBM_Joined_App5;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.univ.Entities.Clerk;
import com.univ.Entities.Employee;
import com.univ.Entities.Manager;

public class App 
{
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration();
        cfg.configure("hbm.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        
        Manager m = new Manager(101, "Rahul", 45000, 20, "IT");
        Clerk c = new Clerk(104, "Geeta", 25000, 2000, 3000);
        
       
        session.save(m);
        session.save(c);
        
        tnx.commit();
        session.close();
        sf.close();
    }
}