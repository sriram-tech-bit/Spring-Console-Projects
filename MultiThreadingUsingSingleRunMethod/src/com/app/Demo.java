package com.app;

import java.util.Scanner;

public class Demo  extends Thread{
	 public void run() {
	Thread t=Thread.currentThread();
	  String name=t.getName();
	  if(name.equals("Bank")) {
		  Bank();
		  
	  
            }
	  else if(name.equals("Add")) {
		  Add();
	  }
	  else {
		  Sub();
	  }
	  
	  
	 }
	 
	 public void Bank() {
    Scanner sc= new Scanner(System.in);
    System.out.println("Hello user this your Bank Detail");
		 
	 }
	 
	 public  void Add() {
		  System.out.println("Hello user this your Addition  Detail");
			 
		 
	 }
	 
	 public void Sub() {
		  System.out.println("Hello user this your sub Detail");
			 
	 }
	

}
