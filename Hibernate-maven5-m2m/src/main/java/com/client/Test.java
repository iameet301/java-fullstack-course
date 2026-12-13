package com.client;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Student;
import com.entity.Subject;

public class Test {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Subject subject1 = new Subject();
        subject1.setSubjectName("Java");

        Subject subject2 = new Subject();//
        subject2.setSubjectName("Hibernate");

        Subject subject3 = new Subject();
        subject3.setSubjectName("MySQL");

        List<Subject> listOfSubjects = Arrays.asList(subject1, subject2, subject3);

        Student student1 = new Student();
        student1.setStudentName("Meet");//
        student1.setSubjects(listOfSubjects);

        Student student2 = new Student();
        student2.setStudentName("Verma");
        student2.setSubjects(listOfSubjects);

        Student student3 = new Student();
        student3.setStudentName("Patil");
        student3.setSubjects(listOfSubjects);

        List<Student> listOfStudents = Arrays.asList(student1, student2, student3);

        subject1.setStudents(listOfStudents);
        subject2.setStudents(listOfStudents);
        subject3.setStudents(listOfStudents);

        // Save all students so each student row and join-table link is persisted
        session.persist(student1);
        session.persist(student2);
        session.persist(student3);

        transaction.commit();
        session.close();
        sessionFactory.close();

        System.out.println("ManyToMany data saved successfully.");
    }
}