package com.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Human;
import com.entity.Person;

public class Test {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Person ok = new Person();
        ok.setName("meet");

        Human good = new Human();
        good.setDepartment("sales");
        good.setSalary(50000);

        session.persist(ok);
        session.persist(good);

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
