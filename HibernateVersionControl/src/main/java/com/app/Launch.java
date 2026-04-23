package com.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Launch {

	public static void main(String[] args) {
	Configuration c=new Configuration();
	    c.configure();
  SessionFactory sf=c.buildSessionFactory();
    Session se=sf.openSession();
    Transaction tx=se.beginTransaction();
   try {
  /* BankDetails bd=new BankDetails();
     bd.setAccName("sriram");
    bd. setAccType("saving");
    bd.setBalance(2000);
     bd.setAccNum(1);
      se.persist(bd);
      
     */
	   
	BankDetails bd=se.find(BankDetails.class, 1);
	BankDetails bd1=se.find(BankDetails.class, 1);
	 
	//System.out.println(bd);
	//System.out.println(bd1);
	se.evict(bd);
	//System.out.println(bd1);
	//se.evict(bd1);
	//System.out.println(bd);

	//System.out.println(bd);
	System.out.println(bd1);
	se.clear();
	System.out.println(bd1);
	
	
	
	
  
	  
  }
	
  
 
       
    
   
   catch(Exception e) {
	   tx.rollback();
	   e.printStackTrace();
   }
		
		

	

}
}
