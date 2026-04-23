package com.app.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.bean.Student;

public class Test {

	public static void main(String[] args) {
 AnnotationConfigApplicationContext container=new AnnotationConfigApplicationContext();
  container.scan("com.app.bean");
  container.refresh();
   Student s=container.getBean(Student.class);
   
   System.out.println(s);
   
   container.close();
   
   
   
  

		

	}

}
