package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        // Build SessionFactory from hibernate.cfg.xml
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Hospital.class)
                .buildSessionFactory();

        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            // =============================================
            // I. INSERT a new record into the database
            // =============================================
            transaction = session.beginTransaction();

            Hospital hospital = new Hospital(
                    "KL Multispeciality Hospital",
                    "A leading hospital providing advanced healthcare services",
                    new Date(),
                    "Active",
                    "Vijayawada, Andhra Pradesh",
                    500
            );

            int generatedId = (int) session.save(hospital);
            transaction.commit();

            System.out.println("=== Record Inserted Successfully ===");
            System.out.println("Generated ID: " + generatedId);

            // =============================================
            // II. VIEW the record based on the ID
            // =============================================
            session.beginTransaction();

            Hospital fetchedHospital = session.get(Hospital.class, generatedId);

            if (fetchedHospital != null) {
                System.out.println("\n=== Record Fetched by ID: " + generatedId + " ===");
                System.out.println("ID          : " + fetchedHospital.getId());
                System.out.println("Name        : " + fetchedHospital.getName());
                System.out.println("Description : " + fetchedHospital.getDescription());
                System.out.println("Date        : " + fetchedHospital.getDate());
                System.out.println("Status      : " + fetchedHospital.getStatus());
                System.out.println("Location    : " + fetchedHospital.getLocation());
                System.out.println("Beds        : " + fetchedHospital.getBeds());
            } else {
                System.out.println("No record found for ID: " + generatedId);
            }

            session.getTransaction().commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
            sessionFactory.close();
        }
    }
}
