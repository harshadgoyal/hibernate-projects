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
        Employee e = new Employee(101, "Radhe", 53000);
        Manager m = new Manager(102, "Mohan", 55000, 10, "CS");
        Clerk c = new Clerk(103, "Shyam", 65000, 1000, 2000);
        
        session.save(e);
        session.save(m);
        session.save(c);
        
        tnx.commit();
        session.close();
        sf.close();
    }
}