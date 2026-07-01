package com.assign.Account_App;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.assign.entities.Account;

/**
 * Hello world!
 *
 */
public class HQLApp6 
{
	static SessionFactory sf = null;
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration();
        cfg.configure("Acc.cfg.xml");
        sf = cfg.buildSessionFactory();
//        System.out.println("***Select all employees***");
//        selectAll();
//        System.out.println("***Select from Account order by***");
//        selectAllOrder();
//        System.out.println("***Select Customer name from Account***");
//        selectAllName();
//        System.out.println("***Select Where And***");
//        selectWhereAnd();
//        System.out.println("***Select Between And***");
//        selectBetweenAnd();
//        System.out.println("***Select In***");
//        selectIn();
//        System.out.println("***Select Like***");
//        selectLike();
        System.out.println("***Select Sum***");
        selectSum();
        

        sf.close();
        
    }
    static void selectWhere()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("from Account where balance >:bal");
         Scanner sc =new Scanner(System.in);
         System.out.println("Enter Balance:");
         double bal = sc.nextDouble();
         q.setParameter("bal", bal);
         List<Account> lst = q.getResultList();
         for (Account account : lst) {
			System.out.println(account);
		}
         trx.commit();
         session.close();
    }
    static void selectWhereAnd()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("from Account where balance >:bal"+" and balance <:bal1");
         Scanner sc =new Scanner(System.in);
         System.out.println("Enter Balance:");
         double bal = sc.nextDouble();
         System.out.println("Enter 2nd balance");
         double bal1 = sc.nextDouble();
         q.setParameter("bal", bal);
         q.setParameter("bal1", bal1);
         List<Account> lst = q.getResultList();
         for (Account account : lst) {
			System.out.println(account);
		}
         trx.commit();
         session.close();
    }
    static void selectBetweenAnd()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("from Account where balance between :bal and :bal1");
         Scanner sc =new Scanner(System.in);
         System.out.println("Enter Balance:");
         double bal = sc.nextDouble();
         System.out.println("Enter 2nd balance");
         double bal1 = sc.nextDouble();
         q.setParameter("bal", bal);
         q.setParameter("bal1", bal1);
         List<Account> lst = q.getResultList();
         for (Account account : lst) {
			System.out.println(account);
		}
         trx.commit();
         session.close();
    }
    static void selectIn()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("from Account where"+" balance in (:bal, :bal1, 9000000)");
         Scanner sc =new Scanner(System.in);
         System.out.println("Enter Balance:");
         double bal = sc.nextDouble();
         System.out.println("Enter 2nd balance");
         double bal1 = sc.nextDouble();
         q.setParameter("bal", bal);
         q.setParameter("bal1", bal1);
         List<Account> lst = q.getResultList();
         for (Account account : lst) {
			System.out.println(account);
		}
         trx.commit();
         session.close();
    }
    static void selectLike()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("from Account where"+" custName like '%r%'");
         
         List<Account> lst = q.getResultList();
         for (Account account : lst) {
			System.out.println(account);
		}
         trx.commit();
         session.close();
    }
    static void selectSum()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
//         Query q = session.createQuery("select sum(balance) from Account");
//         
         Query q = session.createQuery("select avg(balance) from Account");
         
         List<Double> lst = q.getResultList();
         for (Double account : lst) {
//			System.out.println("Sum"+account);
        	 System.out.println("Avg"+account);
		}
         trx.commit();
         session.close();
    }
    static void selectAll()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("from Account");
         List<Account> lst = q.getResultList();
         for (Account account : lst) {
			System.out.println(account);
		}
         trx.commit();
         session.close();
    }
    static void selectAllOrder()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("from Account order by balance desc");
         List<Account> lst = q.getResultList();
         for (Account account : lst) {
			System.out.println(account);
		}
         trx.commit();
         session.close();
    }
    static void selectAllName()
    {
    	 Session session = sf.openSession();
         Transaction trx = session.beginTransaction();
         Query q = session.createQuery("select custName from Account");
         List<String> lst = q.getResultList();
         for (String str : lst) {
			System.out.println(str);
		}
         trx.commit();
         session.close();
    }
}
