package com.client;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Happy;

public class App {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("CRUD");
            System.out.println(" 1 Insert");
            System.out.println(" 2 Get ");
            System.out.println(" 3 Update ");
            System.out.println(" 4 Delete ");
            System.out.println(" 5 Exit ");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    Happy happy = new Happy(id, name);

                    Session session = sessionFactory.openSession();
                    Transaction transaction = session.beginTransaction();
                    session.persist(happy);
                    transaction.commit();
                    session.close();

                    System.out.println("Inserted successfully.");
                }

                case 2 : {
                    System.out.print("Enter ID to fetch: ");
                    int id = sc.nextInt();

                    Session session = sessionFactory.openSession();
                    Happy happy = session.get(Happy.class, id);
                    session.close();

                    if (happy != null) {
                        System.out.println("Found -> ID: " + happy.getId() + ", Name: " + happy.getName());
                    } else {
                        System.out.println("No record found with ID: " + id);
                    }
                }

                case 3 : {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 

                    System.out.print("Enter new Name: ");
                    String newName = sc.nextLine();

                    Session session = sessionFactory.openSession();
                    Transaction transaction = session.beginTransaction();

                    Happy happy = session.get(Happy.class, id);
                    if (happy != null) {
                        happy.setName(newName);
                        session.merge(happy);
                        transaction.commit();
                        System.out.println("Updated successfully.");
                    } else {
                        transaction.rollback();
                        System.out.println("No record found with ID: " + id);
                    }
                    session.close();
                }

                case 4 : {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();

                    Session session = sessionFactory.openSession();
                    Transaction transaction = session.beginTransaction();

                    Happy happy = session.get(Happy.class, id);
                    if (happy != null) {
                        session.remove(happy);
                        transaction.commit();
                        System.out.println("Deleted successfully.");
                    } else {
                        transaction.rollback();
                        System.out.println("No record found with ID: " + id);
                    }
                    session.close();
                }

                case 5 : System.out.println("Exiting...");

  
                default : System.err.println("Invalid choice");
            }

        } while (choice != 5);

        sessionFactory.close();
        sc.close();
    }
}