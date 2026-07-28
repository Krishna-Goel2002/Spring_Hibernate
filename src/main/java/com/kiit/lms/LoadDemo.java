package com.kiit.lms;

import com.kiit.lms.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class LoadDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
        Session session2= factory.openSession();
        //Transaction tx=session1.beginTransaction();

        Student stud1= session1.load(Student.class,1);//not in the cache DB will br queried
        System.out.println(stud1.getRno());
        System.out.println("---------------------------");

        System.out.println(stud1.getSname());
        session1.close();
        factory.close();


    }
}
