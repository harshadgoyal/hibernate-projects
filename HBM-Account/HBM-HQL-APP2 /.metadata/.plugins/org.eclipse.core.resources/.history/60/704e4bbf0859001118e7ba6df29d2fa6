package com.univ.HBM_Single_Table_App5;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.univ.Entities.Clerk;
import com.univ.Entities.Employee;
import com.univ.Entities.Manager;

public class App4 
{
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration();
        cfg.configure("hbm.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        
        Query q = session.createQuery("from Clerk");
        List<Clerk>lst = q.list();
        for (Clerk emp : lst) {
			System.out.println(emp.getEmpId()+"\t"+
					emp.getEmpName()+"\t"+
					emp.getSalary()+"\t"+
					emp.getTa()+"\t"+
					emp.getDa());
		}
        		
        
        tnx.commit();
        session.close();
        sf.close();
    }
}