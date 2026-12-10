package com.client;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entity.Studentoo;

/**
 * Hello world!
 */
public class Test {
    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        // 1. Get all data
        
        Query<Studentoo> allQuery = session.createNamedQuery("getAllData", Studentoo.class);
        List<Studentoo> list = allQuery.list();
        list.forEach(s -> {
            System.out.println(s.getId() + " " + s.getName() + " " + s.getCity());
        });
        

        // 2. Get by id
        /*
        Query<Student> byIdQuery = session.createNamedQuery("getById", Student.class);
        Student s = byIdQuery.getSingleResult();
        System.out.println(s);
        */

        // 3. Update city where id = 1
       // Query<?> updateQuery = session.createNamedQuery("updateName");
       // int updatedRows = updateQuery.executeUpdate();
       // System.out.println("Updated rows: " + updatedRows);

        // 4. Delete where id = 2
        /*
        Query<?> deleteQuery = session.createNamedQuery("deleteById");
        int deletedRows = deleteQuery.executeUpdate();
        System.out.println("Deleted rows: " + deletedRows);
        */

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}