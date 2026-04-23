package com.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Test {

	public static void main(String[] args) {
		Configuration c=new Configuration();
	     c.configure();
	   SessionFactory sf=c.buildSessionFactory();
	   Session se=sf.openSession();
	    Transaction tx=se.beginTransaction();
	  
	    
	    
	     se.createNamedMutationQuery("EmployeeBackUp.FindAll").executeUpdate();
	     tx.commit();
	  		
	           
	   
		
		
	}

}
