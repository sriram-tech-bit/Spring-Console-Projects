package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.app.in.Teacher;

@Component
public class Student {
	@Autowired
	@Qualifier("ta")
     public Teacher t;
      
	 @Override
	 public String toString() {
		return "Student [t=" + t + "]";
	 }

	 
     
	
}
