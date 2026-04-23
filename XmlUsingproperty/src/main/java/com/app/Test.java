package com.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Test {

	public static void main(String[] args) {
	Configuration c=new Configuration();
	       c.addAnnotatedClass(BankDetails.class);
		SessionFactory sf=c.buildSessionFactory();
		Session se=sf.openSession();
	   Transaction tx=se.beginTransaction();
	   BankDetails bd=new BankDetails();
	     bd.setAccName("sriram");
	    bd. setAccType("saving");
	    bd.setBalance(2000);
	     bd.setAccNum(1);
	      se.persist(bd);
	      
	      
	   
	   
		

	}

}
