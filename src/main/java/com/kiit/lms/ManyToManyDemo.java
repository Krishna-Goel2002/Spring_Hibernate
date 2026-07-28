package com.kiit.lms;

import com.kiit.lms.model.Actor;
import com.kiit.lms.model.Dept;
import com.kiit.lms.model.Employee;
import com.kiit.lms.model.Movie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.Arrays;

public class ManyToManyDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
        Transaction tx=session1.beginTransaction();

        Movie movie1=Movie.builder()
                .mmame("Jawan")
                .ryear(2025)
                .build();

        Movie movie2=Movie.builder()
                .mmame("Chennai Exp")
                .ryear(2010)
                .build();

        Movie movie3=Movie.builder()
                .mmame("Padmawat")
                .ryear(2016)
                .build();

        Actor ac1=Actor.builder()
                .amame("SRK")
                .age(61)
                .portfolio(new ArrayList(Arrays.asList(movie1,movie2)))
                .build();

        Actor ac2=Actor.builder()
                .amame("DP")
                .age(40)
                .portfolio(new ArrayList(Arrays.asList(movie2,movie3)))
                .build();


        session1.save(ac1);
        session1.save(ac2);

        tx.commit();
        session1.close();
        factory.close();




    }
}
