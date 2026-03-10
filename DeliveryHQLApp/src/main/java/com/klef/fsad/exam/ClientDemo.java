package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
s
    public static void main(String[] args) 
    {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        Delivery d = new Delivery();
        d.setId(101);
        d.setName("Laptop Delivery");
        d.setDate("10-03-2026");
        d.setStatus("Shipped");
        d.setAddress("Hyderabad");

        session.save(d);

        System.out.println("Record Inserted Successfully");

        tx.commit();


        // Delete Record using HQL with positional parameter

        session.beginTransaction();

        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1, 101);

        int result = q.executeUpdate();

        System.out.println(result + " Record Deleted");

        session.getTransaction().commit();

        session.close();
        sf.close();

    }

}