package com.kodnest.ThirdHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("Enter the id to be removed: ");
    	int id = sc.nextInt(); 
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        
        Student obj = session.get(Student.class, id);
        if(obj!=null) {
        	session.remove(obj);
        	System.out.println("Student removed successfully!");
        }else {
        	System.out.println("Student does not exist!");
        }
        
        transaction.commit();
        
        session.close();
        factory.close();
    }
}
