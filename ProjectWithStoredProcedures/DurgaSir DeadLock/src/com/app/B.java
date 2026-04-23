package com.app;

public class B {
	 A a;

	 public  synchronized void  d2 (A a) {
		
		this.a = a;
		try {
			Thread.sleep(10000);
		}
		catch(Exception e) {
			
		}
		
		
		a.last();
			
		
	 }
	 
	 public synchronized  void  last() {
		 System.out.println("This last  is inside b");
		 
	 }
	 
	 
	

}
