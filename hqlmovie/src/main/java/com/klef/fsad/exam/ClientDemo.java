package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Movie m = new Movie();
        m.setId(1);
        m.setName("ramki");
        m.setDate("11/3/26");
        m.setStatus("active");
        m.setBudget(250);

        session.save(m);

        Query q = session.createQuery(
        "update Movie set name=?1,status=?2 where id=?3");

        q.setParameter(1,"ramki");
        q.setParameter(2,"active");
        q.setParameter(3,1);

        int rows = q.executeUpdate();

        System.out.println("Updated Rows = "+rows);

        tx.commit();
        session.close();
        sf.close();
    }
}