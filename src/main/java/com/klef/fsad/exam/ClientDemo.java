package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Restaurant.class);
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        Restaurant r = new Restaurant();
        r.setName("ABC Restaurant");
        r.setDate(new Date());
        r.setStatus("Open");
        session.persist(r);

        tx.commit();
        System.out.println("Record Inserted");

        Transaction tx2 = session.beginTransaction();

        String hql = "update Restaurant set name=:n, status=:s where id=:i";

        Query q = session.createQuery(hql);
        q.setParameter("n","XYZ Restaurant");
        q.setParameter("s","Closed");
        q.setParameter("i",1);

        int rows = q.executeUpdate();

        tx2.commit();
        System.out.println(rows + " record updated");

        session.close();
        sf.close();
    }
}