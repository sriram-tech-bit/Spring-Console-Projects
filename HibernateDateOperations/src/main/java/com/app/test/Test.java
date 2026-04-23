package com.app.test;

import java.time.LocalDate;
import java.time.LocalTime;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.app.JobSeeker;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Configuration c=new Configuration();
	   c.configure("hibernate.cfg.xml");
	SessionFactory sf=c.buildSessionFactory();
	 Session se=sf.openSession();
	   JobSeeker jb=new JobSeeker();
	   se.persist(jb);
	Transaction tx=se.beginTransaction();
	try {
	jb.setJsid(3);
	jb.setJsAdr("Banglore");
	jb.setJsname("sriram");
	jb.setDob(LocalDate.of(2020 ,5, 24));
	jb.setDoj((LocalTime.of(12, 30)));
	jb.setDom(LocalDate.of(2020,9,20));
	se.persist(jb);
   

		
		
	tx.commit();
  
	}

	catch(Exception e) {
		tx.rollback();
		e.printStackTrace();
	}
	
	
	
		
		
		
	
   
	  
	
	
	
	

	 
		
		

	}

}
