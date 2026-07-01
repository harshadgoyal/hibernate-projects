package com.univ.HBM_Single_Table_App5;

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
        Employee e = new Employee(104, "Rahul", 33000);
        Manager m = new Manager(105, "Geeta", 35000, 20, "IT");
        Clerk c = new Clerk(106, "Meet", 45000, 2000, 3000);
        
        session.save(e);
        session.save(m);
        session.save(c);
        
        tnx.commit();
        session.close();
        sf.close();
    }
}