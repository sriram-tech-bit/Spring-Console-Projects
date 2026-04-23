package com.test.bean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.pw.bean.Student;

public class Test {

	public static void main(String[] args) {
		//Activate the container
	ApplicationContext applicationContext = new 
				ClassPathXmlApplicationContext("applicationContext.xml");
	
	
	//Requesting a bean
	Student student = applicationContext.getBean(Student.class);
	
	System.out.println(student);
	
	Student student1 = applicationContext.getBean(Student.class);
	System.out.println(student1);
	
	
	//closing the container
	((AbstractApplicationContext) applicationContext).close();
	
	}
}
