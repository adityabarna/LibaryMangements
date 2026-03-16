package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {

   public static void main(String[] args) {

       SessionFactory factory =
               new Configuration()
               .configure("hibernate.cfg.xml")
               .addAnnotatedClass(Book.class)
               .addAnnotatedClass(User.class)
               .addAnnotatedClass(Issue.class)
               .buildSessionFactory();

       Session session = factory.openSession();

       session.beginTransaction();

       Book book = new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", 1925);
       User user = new User(1, "Aditya Barna");
       Issue issue = new Issue(1, 1, 1, 2023);

       session.save(book);
       session.save(user);
       session.save(issue);

       session.getTransaction().commit();
       session.close();
       factory.close();

       System.out.println("Data inserted successfully");

   }
}