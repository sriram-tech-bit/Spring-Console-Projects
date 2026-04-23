package com.app;

public class Demo  extends Thread{
    public void run() {
	  
   Thread t=Thread.currentThread();
       String s=t.getName();
       if(s.equals("Typing")) {
    	   typing();
       }
       else if(s.equals("Spell")) {
    	   spell();
       }
       else {
    	   save();
       }
       
  }
    
    public void typing() {
    	try {
    		for(int i=0;i<=5;i++) {
    			System.out.println("Typing");
    			Thread.sleep(2000);
    		}
    	}
    	catch(Exception e) {
    		System.out.println("Typing mistake");
    	}
    	
    }
    public void spell() {
    	try {
    		while(true) {
    			System.out.println("spelling");
    			Thread.sleep(2000);
    		}
    	}
    	catch(Exception e) {
    		System.out.println("Typing mistake");
    	}
    	
    }
    public void save() {
    	try {
    		while(true) {
    			System.out.println("saving");
    			Thread.sleep(2000);
    		}
    	}
    	catch(Exception e) {
    		System.out.println("Typing mistake");
    	}
    	
    }
	
	
	
}
