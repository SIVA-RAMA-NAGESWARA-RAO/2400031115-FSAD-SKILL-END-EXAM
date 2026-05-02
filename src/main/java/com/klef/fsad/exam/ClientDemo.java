package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = null;
        Session session = null;
        
        try {
            sf = new Configuration().configure().buildSessionFactory();
            session = sf.openSession();
            Transaction tx = session.beginTransaction();

            // I. Insert Record using persistent object
            Payment p1 = new Payment();
            p1.setName("Online Payment");
            p1.setDate(new Date());
            p1.setStatus("Success");
            session.save(p1);

            Payment p2 = new Payment();
            p2.setName("Card Payment");
            p2.setDate(new Date());
            p2.setStatus("Pending");
            session.save(p2);

            Payment p3 = new Payment();
            p3.setName("Cash Payment1");
            p3.setDate(new Date());
            p3.setStatus("Failed1");
            session.save(p3);

            System.out.println("Records Inserted Successfully");

            tx.commit();

            // II. Delete using HQL with Named Parameter
            Transaction tx2 = session.beginTransaction();
            
            Query q = session.createQuery("delete from Payment where id = :pid");
            q.setParameter("pid", 1);
            int result = q.executeUpdate();

            tx2.commit();

            System.out.println("Record Deleted Successfully. Rows affected: " + result);
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
            if (sf != null) {
                sf.close();
            }
        }
    }
}
