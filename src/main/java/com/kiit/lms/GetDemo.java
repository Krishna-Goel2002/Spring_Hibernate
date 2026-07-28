package com.kiit.lms;

import com.kiit.lms.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class GetDemo {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
       // cfg.configure("hibernate.cfg.xml");
        cfg.configure();
        SessionFactory factory=cfg.buildSessionFactory();
        System.out.println(factory.isClosed());

        Session session1= factory.openSession();
        Session session2= factory.openSession();
        //Transaction tx=session1.beginTransaction();

        Student stud1= session1.get(Student.class,1);//not in the cache DB will br queried
        System.out.println(stud1);

        Student stud2= session1.get(Student.class,1);//now object in the cache DB will not be queried
        System.out.println(stud2);

        Student stud3= session2.get(Student.class,1);//now object in the not cache it will check in  second cacheable memory
        System.out.println(stud3);

        Student stud4= session2.get(Student.class,1);//now object in the cache DB will not be queried
        System.out.println(stud4);

        Student stud5= session2.get(Student.class,77);//to get a roll no that is not present anywhere
        System.out.println(stud5);

        System.out.println(stud1==stud2);
        System.out.println(stud1==stud3);
        System.out.println(stud4==stud3);

        session1.close();
        factory.close();


    }
}
