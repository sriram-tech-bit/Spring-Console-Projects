package com.app;

public class Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	Demo d1=new Demo();
	Demo d2=new Demo();
	Demo d3=new Demo();
	
	d1.setName("Typing");
	d2.setName("Spell");
	d3.setName("Save");

	
    d1.start();
   
	d2.setDaemon(true);
	d2.setPriority(5);
	d2.start();
	
	d3.setDaemon(true);
	d3.setPriority(4);
	d3.start();
	

	

	}

}
