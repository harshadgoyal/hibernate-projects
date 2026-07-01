package com.univ.HBM_HQL_APP2;

import java.util.List;
import java.util.Scanner;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.univ.entities.Employee;

/**
 * Hello world!
 *
 */
public class NativeApp2 
{
	static SessionFactory sf = null;
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration();
        cfg.configure("hbm.cfg.xml");
        sf = cfg.buildSessionFactory();
//        System.out.println("**Select All Employee**");
//        selectAll();
//        System.out.println("**Select All Employee order by name**");
//        selectAllOrder();
//        System.out.println("**Select Empname**");
//        selectAllEmpName();
        System.out.println("**Select Empname and salary from employee**");
        selectAllEmpNameAndSalary();
//        System.out.println("**Select salary where**");
//        selectWhere();
//        System.out.println("**Select salary where and**");
//        selectWhereAnd();
//        System.out.println("**Select salary between and**");
//        selectBetweenAnd();
//        System.out.println("**Select salary In**");
//        selectIn();
//        System.out.println("**Select Like**");
//        selectLike();
//        System.out.println("**Select Sum**");
//        selectSum();
        sf.close();
        
    }
    static void selectWhere()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
//        Query q = session.createQuery("from Employee  where salary<:sal");
        SQLQuery q = session.createSQLQuery("select * from emp  where salary<?");
        q.addEntity(Employee.class);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary : ");
        double sal = sc.nextDouble();
        q.setParameter(1, sal);	
        List<Employee>lst = q.getResultList();
        for (Employee employee : lst) {
			System.out.println(employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectWhereAnd()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select * from emp where salary>? and salary<?");
        q.addEntity(Employee.class);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary : ");
        double sal = sc.nextDouble();
        System.out.println("Enter 2nd salary : ");
        double sal1 = sc.nextDouble();
        q.setParameter(1, sal);
        q.setParameter(2, sal1);
        List<Employee>lst = q.getResultList();
        for (Employee employee : lst) {
			System.out.println(employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectBetweenAnd()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select * from emp where "+"salary between ? and ?");
        q.addEntity(Employee.class);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary : ");
        double sal = sc.nextDouble();
        System.out.println("Enter 2nd salary : ");
        double sal1 = sc.nextDouble();
        q.setParameter(1, sal);
        q.setParameter(2, sal1);
        List<Employee>lst = q.getResultList();
        for (Employee employee : lst) {
			System.out.println(employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectSum()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
//        SQLQuery q = session.createSQLQuery("select sum(salary) from emp");
        SQLQuery q = session.createSQLQuery("select avg(salary) from emp");
      
        List<Double>lst = q.getResultList();
        for (Double employee : lst) {
//			System.out.println("sum :"+employee);
        	System.out.println("avg :"+employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectLike()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select * from emp where emp_Name"+" like '%m%'");
        q.addEntity(Employee.class);
        List<Employee>lst = q.getResultList();
        for (Employee employee : lst) {
			System.out.println(employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectIn()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select * from emp where "+"salary in (?, ?, 50000)");
        q.addEntity(Employee.class);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary : ");
        double sal = sc.nextDouble();
        System.out.println("Enter 2nd salary : ");
        double sal1 = sc.nextDouble();
        q.setParameter(1, sal);
        q.setParameter(2, sal1);
        List<Employee>lst = q.getResultList();
        for (Employee employee : lst) {
			System.out.println(employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectAll()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select * from emp");
        q.addEntity(Employee.class);
        List<Employee>lst = q.getResultList();
        for (Employee employee : lst) {
			System.out.println(employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectAllOrder()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select * from emp order by emp_name desc");
        q.addEntity(Employee.class);
        List<Employee>lst = q.getResultList();
        for (Employee employee : lst) {
			System.out.println(employee);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectAllEmpName()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select emp_name from emp");
        List<String>lst = q.getResultList();
        for (String string : lst) {
			System.out.println(string);
		}
        
        tnx.commit();
        session.close();
       
    }
    static void selectAllEmpNameAndSalary()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
        SQLQuery q = session.createSQLQuery("select emp_name,salary from emp");
        List<Object[]>lst = q.getResultList();
        for (Object[] objects : lst) {
			System.out.println(objects[0]+"\t"+objects[1]);
		}
        
        tnx.commit();
        session.close();
       
    }
}
