package com.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class Teacher {
	@Value("90")
  private int id;
	@Value("Kavitha")
  private  String name;
	
	@PostConstruct
	 public void init() {
		 System.out.println(id);
		 System.out.println(name);
		 
		 
 }
  
}
