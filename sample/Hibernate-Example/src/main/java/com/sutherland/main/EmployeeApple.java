package com.sutherland.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.sutherland.entity.Employee;

public class EmployeeApple {
	public static void main(String[] args) {
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tran = session.beginTransaction();
		
		Employee empl = new Employee();
		empl.setId(105);
		empl.setEmpname("ram");
		empl.setSalary(7400);
		
		session.save(empl);
		tran.commit();
		session.close();
		factory.close();
	}

}
