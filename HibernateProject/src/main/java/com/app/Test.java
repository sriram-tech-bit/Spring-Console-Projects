package com.app;

import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Test {

	public static void main(String[] args) throws IOException {
		
	Configuration cfg=	new Configuration();
	  cfg.configure();
	  SessionFactory sf=cfg.buildSessionFactory();
	  Session se=sf.openSession();
	  Transaction tx = se.beginTransaction();
	 try {

	  Student s=se.find(Student.class,4);
	     if(s!=null) {
	      se.remove(s);
	     }
	     
	     tx.commit();
	 }
	 catch(Exception e) {
       
         tx.rollback();
         e.printStackTrace();
    
	 }
  
  
  
	 
	  
	 
	  
  
  
  
 
  
  
	  
	  

	}

}
