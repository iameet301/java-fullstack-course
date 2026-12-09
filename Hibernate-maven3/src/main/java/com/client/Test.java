package com.client;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.entity.Student;

public class Test {

    public static void main(String[] args) {

        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        // Insert
       //Student s = Student.builder().studentName("akshay").build();
       //session.persist(s);
        //transaction.commit();

        // Fetch all data
        String hql = "from Student";
        Query<Student> q = session.createQuery(hql, Student.class);
        List<Student> list = q.getResultList();

       list.forEach(s -> {
            System.out.println(s.getStudentId() + " " + s.getStudentName());        });

        // Fetch single data
//        String hql = "from Student where studentId = 1";
//        Query<Student> q = session.createQuery(hql, Student.class);
//        Student s = q.getSingleResult();
//        System.out.println(s);

        // Update
//        String hql = "update Student set studentName='sagar' where studentId=1";
//        Query<?> q = session.createQuery(hql);
//        q.executeUpdate();
//        transaction.commit();

        // Delete
       // String hql = "delete from Student where studentId=1";
        //Query<?> q = session.createQuery(hql);
       // q.executeUpdate();

       // transaction.commit();

        session.close();
        sessionFactory.close();
    }
}
