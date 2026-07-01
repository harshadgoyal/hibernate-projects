package com.assign.Account_App;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.assign.entities.Account;

/**
 * Hello world!
 *
 */
public class App5 
{
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration();
        cfg.configure("Acc.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction trx = session.beginTransaction();
        Account A = session.load(Account.class, 2);
        System.out.println(A);
        trx.commit();
        session.close();
        sf.close();
        
    }
}
