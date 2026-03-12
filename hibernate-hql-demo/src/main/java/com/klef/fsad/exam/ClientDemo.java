package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Service s = new Service();
        s.setId(101);
        s.setName("Cloud Service");
        s.setDate(new Date());
        s.setStatus("Active");
        s.setDescription("AWS Deployment");

        session.save(s);
        tx.commit();

        session.beginTransaction();

        String hql = "update Service set name=:n, status=:s where id=:i";
        Query q = session.createQuery(hql);
        q.setParameter("n","Updated Service");
        q.setParameter("s","Completed");
        q.setParameter("i",101);

        q.executeUpdate();
        session.getTransaction().commit();

        session.close();
        sf.close();

        System.out.println("Insert and Update completed");
    }
}
