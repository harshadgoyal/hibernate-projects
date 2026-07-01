package com.univ.HBM_HQL_APP2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;

import com.univ.entities.Employee;

/**
 * Hello world!
 *
 */
public class CriteriaApp2 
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
//        System.out.println("**Select Empname and salary from employee**");
//        selectAllEmpNameAndSalary();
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
        System.out.println("**Select Sum**");
        selectSum();
        sf.close();
        
    }
    static void selectWhere()
    {
    	Session session = sf.openSession();
        Transaction tnx = session.beginTransaction();
//        Query q = session.createQuery("from Employee  where salary<:sal");
        Criteria q = session.createCriteria(Employee.class);
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary : ");
        double sal = sc.nextDouble();
        
//       q.add(Restrictions.le("salary", sal));
        q.add(Restrictions.eq("salary", sal));
        List<Employee>lst = q.list();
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
//        Query q = session.createQuery("from Employee where "+"salary between :sal and :sal1");
        Criteria q = session.createCriteria(Employee.class);
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary : ");
        double sal = sc.nextDouble();
        System.out.println("Enter 2nd salary : ");
        double sal1 = sc.nextDouble();
        q.add(Restrictions.between("salary", sal, sal1));
        
        List<Employee>lst = q.list();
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
//        Query q = session.createQuery("select sum(salary) from Employee ");
//        Query q = session.createQuery("select avg(salary) from Employee ");
        Criteria q = session.createCriteria(Employee.class);
        ProjectionList pList = Projections.projectionList();
        pList.add(Projections.sum("salary"));
        q.setProjection(pList);
        
        List<Double>lst = q.list();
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
//        Query q = session.createQuery("from Employee where empName"+" like '%m%'");
        Criteria q = session.createCriteria(Employee.class);
        q.add(Restrictions.like("empName", "%m%"));
        
        List<Employee>lst = q.list();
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
//        Query q = session.createQuery("from Employee where "+"salary in (:sal, :sal1, 50000)");
        Criteria q = session.createCriteria(Employee.class);
        	
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary : ");
        double sal = sc.nextDouble();
        System.out.println("Enter 2nd salary : ");
        double sal1 = sc.nextDouble();
        
        ArrayList<Double>A = new ArrayList<Double>();
        A.add(sal);
        A.add(sal1);
        A.add(125000.0);
        q.add(Restrictions.in("salary", A));
        List<Employee>lst = q.list();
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
//        Query q = session.createQuery("from Employee");
        Criteria q = session.createCriteria(Employee.class);
        List<Employee>lst = q.list();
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
//        Query q = session.createQuery("from Employee order by empName desc");
        Criteria q = session.createCriteria(Employee.class);
        q.addOrder(Order.desc("empName"));
        List<Employee>lst = q.list();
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
//        Query q = session.createQuery("select empName from Employee");
        Criteria q = session.createCriteria(Employee.class);
        ProjectionList pList = Projections.projectionList();
        pList.add(Projections.property("empName"));
        q.setProjection(pList);
        List<String>lst = q.list();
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
//        Query q = session.createQuery("select empName,salary from Employee");
        Criteria q = session.createCriteria(Employee.class);
        ProjectionList pList = Projections.projectionList();
        pList.add(Projections.property("empName"));
        pList.add(Projections.property("salary"));
        q.setProjection(pList);
        List<Object[]>lst = q.list();
        for (Object[] objects : lst) {
			System.out.println(objects[0]+"\t"+objects[1]);
		}
        
        tnx.commit();
        session.close();
       
    }
}
