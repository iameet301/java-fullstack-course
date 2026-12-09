package com.client;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.SharedSessionContract;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Country;
import com.entity.President;

public class App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		President p = new President();
		p.setPresidentName("Droupadi Murmu");

		Country c = new Country();
		c.setCountryName("India");
		c.setPresident(p);

		org.hibernate.Transaction tx = ((SharedSessionContract) session).beginTransaction();
		//--insert --//
		//session.persist(c);
		//tx.commit();

		Country con = ((org.hibernate.Session) session).get(Country.class, 1);

		System.out.println(con.getCountryId() + " " + con.getCountryName());
		session.close();
		sf.close();

		System.out.println("Data Inserted Successfully");
	}
}
