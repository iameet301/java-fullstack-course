package com.client;

import java.util.List;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entity.R1;

import com.entity.R1;

/**
 * Hello world!
 */
public class Test {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Query<R1> query = session.createNamedQuery("getAllData", R1.class);
        List<R1> list = query.list();

        list.forEach(s -> {
            System.out.println(s.getId() + " " + s.getName() + " " + s.getCity());
        });

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}