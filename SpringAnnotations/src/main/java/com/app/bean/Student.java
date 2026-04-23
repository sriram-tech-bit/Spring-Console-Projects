package com.app.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("29")
	private int age;
	@Value("sriram")
	private String name;
	@Value("Atmakur")
	private String Address;
	
	public String toString() {
		return "StudentAge:"+age+"\n"+"Student Name:"+name+"\n"+"student Address:"+
	Address+"\n";
	}
	
	
	
	

}
