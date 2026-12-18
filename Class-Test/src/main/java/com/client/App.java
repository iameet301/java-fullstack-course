package com.client;

import java.util.Scanner;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Vision;

public class App {
	public static void main(String[] args) {
		Configuration configuration=new Configuration().configure("Hibernate.cfg.xml");
		SessionFactory sessionFactory=Configuration.buildSessionFactory();
		
		Scanner sc=new Scanner(System.in);
		
		int choice;
		
		do {
			System.out.println();
			System.out.println("INSERT----->1");
			System.out.println("UPDATE----->2");
			System.out.println("DELETE----->3");
			System.out.println("SHOW------->4");
			System.out.println("CHOOSE AS YOU DO");
			
			choice = sc.nextInt();	
		}
		
		switch(choice) {
			case 1:{
			
				System.out.println("Enter ID");
				int id=sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter NAME");
				String name=sc.nextLine();
				
				Vision vs=new Vision(id,name);
				
				SessionFactory sessionFactory=new SessionFactory().openSession();
				Session session=Session.
				
				
				
				
			}
		
		}
	}

}
