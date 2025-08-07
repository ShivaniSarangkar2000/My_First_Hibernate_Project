package com.tka;

import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class SaveEmployee {

	public static void main(String[] args) {
		Configuration cfg = new Configuration();

		cfg.configure("hibernate.cfg.xml");

		cfg.addAnnotatedClass(Employee.class);

		// Create Session-Factory
		SessionFactory sf = cfg.buildSessionFactory();

		Session session = sf.openSession();
		
		Employee employee = new Employee(102,"Shiva",24);
		
		session.save(employee);
		
		session.beginTransaction().commit();
		

	}

}
