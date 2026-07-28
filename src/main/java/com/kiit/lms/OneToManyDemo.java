package com.kiit.lms;

import com.kiit.lms.model.CheifMinister;
import com.kiit.lms.model.Dept;
import com.kiit.lms.model.Employee;
import com.kiit.lms.model.State;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.Arrays;

public class OneToManyDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
        Transaction tx=session1.beginTransaction();
        Employee emp1=Employee.builder()
                .ename("Alice")
                .salary(800.0)
                .build();

        Employee emp2=Employee.builder()
                .ename("Bob")
                .salary(900.0)
                .build();

        Employee emp3=Employee.builder()
                .ename("Jack")
                .salary(550.0)
                .build();

        Employee emp4=Employee.builder()
                .ename("Ron")
                .salary(1800.0)
                .build();

        Dept d1=Dept.builder()
                        .dname("Sales")
                                .city("Mumbai")
                .employees(new ArrayList<>(Arrays.asList(emp1,emp2)))
                                        .build();

        Dept d2=Dept.builder()
                        .dname("IT")
                                .city("Pune")
                .employees(new ArrayList<>(Arrays.asList(emp3,emp4)))
                                        .build();


        session1.save(d1);
        session1.save(d2);

        tx.commit();
        session1.close();
        factory.close();




    }
}
