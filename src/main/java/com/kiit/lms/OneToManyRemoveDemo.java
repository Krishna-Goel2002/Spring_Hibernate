package com.kiit.lms;

import com.kiit.lms.model.Dept;
import com.kiit.lms.model.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.Arrays;

public class OneToManyRemoveDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
        Transaction tx=session1.beginTransaction();
        Dept d1=session1.get(Dept.class,1);
        session1.remove(d1);
        tx.commit();
        session1.close();
        factory.close();




    }
}
