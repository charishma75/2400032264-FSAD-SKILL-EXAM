package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Hospital.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        // Insert Record
        Hospital h = new Hospital();
        h.setName("City Hospital");
        h.setDescription("Multi Speciality Hospital");
        h.setDate(new Date());
        h.setStatus("Active");

        session.save(h);

        session.getTransaction().commit();

        System.out.println("Record Inserted Successfully");

        // View Record by ID
        Session session2 = sf.openSession();

        Hospital h2 = session2.get(Hospital.class, 1);

        if(h2 != null)
        {
            System.out.println("ID : " + h2.getId());
            System.out.println("Name : " + h2.getName());
            System.out.println("Description : " + h2.getDescription());
            System.out.println("Status : " + h2.getStatus());
        }
        else
        {
            System.out.println("Record Not Found");
        }

        session2.close();
        sf.close();
    }
}