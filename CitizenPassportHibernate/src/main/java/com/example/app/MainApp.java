package com.example.app;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.entity.*;
import com.example.util.HibernateUtil;

public class MainApp {
    public static void main(String[] args) {

        Passport passport = new Passport("X1234567");
        Citizen citizen = new Citizen("John Doe", passport);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(citizen);  

        tx.commit();
        session.close();

        System.out.println("Citizen and Passport saved successfully!");
    }
}
