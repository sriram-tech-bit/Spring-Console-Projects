package com.app.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.ApplicationConfig;
import com.app.Student;

public class Test {

	public static void main(String[] args) {
	AnnotationConfigApplicationContext sc=
			new AnnotationConfigApplicationContext(ApplicationConfig.class);
	 Student s =sc.getBean(Student.class);
	 System.out.println(s);
	 sc.close();

	}

}
