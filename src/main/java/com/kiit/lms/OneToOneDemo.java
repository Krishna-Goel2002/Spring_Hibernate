package com.kiit.lms;

import com.kiit.lms.model.CheifMinister;
import com.kiit.lms.model.State;
import com.kiit.lms.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOneDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
        Transaction tx=session1.beginTransaction();
        CheifMinister cm1=CheifMinister.builder()
                                        .cmname("Yogi")
                                        .age(60)
                                        .build();

        CheifMinister cm2=CheifMinister.builder()
                                        .cmname("Patel")
                                        .age(65)
                                        .build();

        CheifMinister cm3=CheifMinister.builder()
                                        .cmname("Sharma")
                                        .age(70)
                                        .build();

        State st1=State.builder()
                        .sname("UP")
                        .scapital("Lucknow")
                        .cheifMinister(cm1)
                        .build();

        State st2=State.builder()
                        .sname("GJ")
                        .scapital("Ahemdabad")
                        .cheifMinister(cm2)
                        .build();

        State st3=State.builder()
                        .sname("Rj")
                        .scapital("Jaipur")
                        .cheifMinister(cm3)
                        .build();

        session1.save(st1);
        session1.save(st2);
        session1.save(st3);

        tx.commit();
        session1.close();
        factory.close();




    }
}
