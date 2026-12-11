package com.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Studenttt;
import com.entity.Address;


public class Test {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Studenttt s = new Studenttt();
        s.setName("akshay");
        s.setAddress(new Address("pune", "mh"));
        
        Studenttt s1 = new Studenttt();
        s.setName("meet");
        s.setAddress(new Address("mumbai", "Gj"));

        session.persist(s);
        transaction.commit();
    }

}