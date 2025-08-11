package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StoreData {

	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		
		SessionFactory sf = cfg.buildSessionFactory();
		
		Session session = sf.openSession();
		
		Transaction t = session.beginTransaction();
		
//		Employee emp = new Employee();
//		emp.setEmp_name("lokesh");
//		emp.setEmp_cmp("software");
//		emp.setEmp_salary(20000);
//		session.persist(emp);
		
		Employee emp = session.get(Employee.class, 1);
		System.out.println(emp.getId()+" "+emp.getEmp_name()+" "+emp.getEmp_cmp()+" "+emp.getEmp_salary());
		
		emp.setEmp_name("varun");
		emp.setEmp_cmp("Ai");
		emp.setEmp_salary(40000);
		
		session.persist(emp);
		
		
		t.commit();
		
		System.out.println("Done.");
		session.close();

	}

}
