package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.*;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT DATA
        Transport t1 = new Transport("Bus", new Date(), "Active", "Public", 50);
        Transport t2 = new Transport("Train", new Date(), "Delayed", "Rail", 120);

        session.save(t1);
        session.save(t2);

        tx.commit();

        System.out.println("Inserted Successfully\n");

        // HQL QUERY
        session.beginTransaction();

        Query<Transport> q = session.createQuery(
            "FROM Transport t WHERE t.id >= :minId", Transport.class);

        q.setParameter("minId", 0);

        List<Transport> list = q.getResultList();

        for(Transport t : list)
        {
            System.out.println(
                t.getId()+" "+
                t.getName()+" "+
                t.getStatus()+" "+
                t.getType()+" "+
                t.getFare()
            );
        }

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}