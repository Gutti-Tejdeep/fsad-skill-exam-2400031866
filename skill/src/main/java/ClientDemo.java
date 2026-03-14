package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.*;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        Invoice inv = new Invoice("Laptop Purchase", new Date(), "Paid", 45000);
        session.save(inv);

        tx.commit();

        // HQL Query to View All Records
        Query<Invoice> query = session.createQuery("from Invoice", Invoice.class);

        List<Invoice> list = query.list();

        for(Invoice i : list)
        {
            System.out.println("ID : " + i.getId());
            System.out.println("Name : " + i.getName());
            System.out.println("Date : " + i.getDate());
            System.out.println("Status : " + i.getStatus());
            System.out.println("Amount : " + i.getAmount());
            System.out.println("--------------------");
        }

        session.close();
        sf.close();
    }
}