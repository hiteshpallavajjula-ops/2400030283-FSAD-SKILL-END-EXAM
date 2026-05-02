package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    // ── Shared SessionFactory ──────────────────────────────────────────────
    static SessionFactory factory =
            new Configuration().configure("hibernate.cfg.xml")
                               .buildSessionFactory();

    public static void main(String[] args) {

        // I.  Insert records using persistent objects
        insertRecords();

        // II. Update Name and Status by ID using HQL named parameters
        updateRecord(1, "The Grand Spice", "Closed");
        updateRecord(2, "Ocean Blue Bistro", "Open");

        // Show all records after operations
        fetchAllRecords();

        factory.close();
    }

    // ── I. INSERT ──────────────────────────────────────────────────────────
    static void insertRecords() {
        Session session = factory.openSession();
        Transaction tx  = session.beginTransaction();

        Restaurant r1 = new Restaurant("Spice Garden",
                LocalDate.of(2024, 1, 15), "Open", "Hyderabad", "Indian");

        Restaurant r2 = new Restaurant("Blue Ocean",
                LocalDate.of(2024, 3, 20), "Open", "Mumbai", "Seafood");

        Restaurant r3 = new Restaurant("Green Leaf",
                LocalDate.of(2023, 11, 5), "Closed", "Bangalore", "Vegan");

        // Persistent objects – saved via session
        session.save(r1);
        session.save(r2);
        session.save(r3);

        tx.commit();
        session.close();

        System.out.println("✅ Records Inserted Successfully!");
    }

    // ── II. UPDATE via HQL Named Parameters ───────────────────────────────
    static void updateRecord(int id, String newName, String newStatus) {
        Session session = factory.openSession();
        Transaction tx  = session.beginTransaction();

        // HQL with named parameters (:id, :name, :status)
        String hql = "UPDATE Restaurant r SET r.name = :name, " +
                     "r.status = :status WHERE r.id = :id";

        Query query = session.createQuery(hql);
        query.setParameter("name",   newName);
        query.setParameter("status", newStatus);
        query.setParameter("id",     id);

        int rowsAffected = query.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("✅ Updated " + rowsAffected +
                           " row(s) for ID = " + id);
    }

    // ── FETCH ALL (HQL SELECT) ─────────────────────────────────────────────
    static void fetchAllRecords() {
        Session session = factory.openSession();

        String hql = "FROM Restaurant";
        Query<Restaurant> query = session.createQuery(hql, Restaurant.class);
        List<Restaurant> list   = query.getResultList();

        System.out.println("\n📋 All Restaurant Records:");
        System.out.println("─────────────────────────────────────────────");
        for (Restaurant r : list) {
            System.out.println(r);
        }

        session.close();
    }
}