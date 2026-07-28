package com.kiit.lms;

import com.kiit.lms.model.Actor;
import com.kiit.lms.model.Movie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.Arrays;

public class ManyToManyGetDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
      //  Transaction tx=session1.beginTransaction();
        Actor actor=session1.get(Actor.class,2);
        Movie movie=session1.get(Movie.class,1);

        System.out.println(actor.getPortfolio());
        session1.close();
        factory.close();




    }
}
