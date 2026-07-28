package com.kiit.lms;

import com.kiit.lms.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
        Transaction tx=session1.beginTransaction();
        Student s1=new Student();
        s1.setPer(78.9);
        s1.setSname("Alice");

        Student s2=new Student();
        s2.setPer(78.9);
        s2.setSname("Ben");

        Student s3=new Student();
        s3.setPer(78.9);
        s3.setSname("Alice");

        session1.save(s1);
        session1.save(s2);
        session1.save(s3);


        tx.commit();
        session1.close();
        factory.close();

        Student s4=Student.builder().sname("virat").build();


    }
}
