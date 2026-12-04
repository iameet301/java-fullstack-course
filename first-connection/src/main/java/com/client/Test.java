package com.client;

import java.awt.datatransfer.Transferable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Stud;

public class Test {
	public static void main(String[] args) {
		Stud e=new Stud(1,"meet");
		Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sessionFactory=configuration.buildSessionFactory();
		Session session=sessionFactory.openSession();
		Transaction transaction= session.beginTransaction();
		
		//session.persist(e);
		//transaction.commit();
		
		//get
		
		//Stud stud=session.get(Stud.class, 1);
		//System.out.println(stud.getId()+" "+stud.getName());
		
		///update
		//Stud stud=session.get(Stud.class,1);
		//stud.setName("haapy");
		//session.merge(stud);
		//transaction.commit();87
		
		//delete
		
		Stud stud=session.get(Stud.class, 1);
		session.remove(stud);
		transaction.commit();
		
	}
}
