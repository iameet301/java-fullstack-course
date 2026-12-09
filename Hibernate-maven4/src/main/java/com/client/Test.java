package com.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Capital;
import com.entity.State;

public class Test {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        State state = new State();
        state.setStateName("Maharashtra");

        Capital capital = new Capital();
        capital.setCapitalCity("Mumbai");

        // Link both sides of the bidirectional relationship
        capital.setState(state);
        state.setCapital(capital);

        session.persist(state);
        transaction.commit();
        System.out.println("Saved State and Capital successfully.");

        // Fetch and verify from both directions
       // State fetchedState = session.get(State.class, state.getStateId());
       // (fetchedState != null) {
        //    System.out.println(
        //        "State: " + fetchedState.getStateName() +
         //       " -> Capital: " + fetchedState.getCapital().getCapitalCity()
        //    );
        //}

        session.close();
        sessionFactory.close();
    }
}