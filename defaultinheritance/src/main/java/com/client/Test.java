package com.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Good;
import com.entity.Okk;

public class Test {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Okk ok = new Okk();
        ok.setName("meet");

        Good good = new Good();
        good.setName("hello");
        good.setCity("pune");

        session.persist(ok);
        session.persist(good);

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
