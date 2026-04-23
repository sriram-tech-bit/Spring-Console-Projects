package com.app;

public class Deadlock extends Thread {
	A a =new A();
	B b=new B();
	
	public void run() {
		a.d(b);
		
		
	}
	public void m1(Deadlock mt) {
		mt.start();
		b.d2(a);
		
	}
	public static void main(String[] args) {
	   Deadlock mt=new Deadlock();
	    mt.m1(mt);
	   
	   
		
	}

}
