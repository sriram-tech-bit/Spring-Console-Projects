package com.app;

public class A {
    B b;

public  synchronized  void 	d(B b) {
		
		this.b = b;
		try {
			Thread.sleep(10000);
		}
		catch(Exception e) {
			
		}
		
		
		b.last();
	}
	
	public synchronized  void last() {
		
		System.out.println("This last is inside in A");
	}
	
	
	
    
    
    
    
	

	
	
	

}
