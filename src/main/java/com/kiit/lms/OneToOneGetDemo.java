package com.kiit.lms;

import com.kiit.lms.model.CheifMinister;
import com.kiit.lms.model.State;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOneGetDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
       // Transaction tx=session1.beginTransaction();
        State st1=session1.get(State.class,1);
        System.out.println(st1.getScapital());

        System.out.println(st1.getCheifMinister().getCmname());

        session1.close();
        factory.close();




    }
}
