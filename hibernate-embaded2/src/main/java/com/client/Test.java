package com.client;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Student3;

public class Test {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Student3 s = Student3.builder()
                .name("meet")
                .subject(Arrays.asList("maths", "sci", "guj"))
                .build();

        session.persist(s);
        transaction.commit();

        session.close();
        sessionFactory.close();
    }
}