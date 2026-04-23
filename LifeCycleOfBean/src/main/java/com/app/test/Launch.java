package com.app.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Launch {

	public static void main(String[] args) {
	AnnotationConfigApplicationContext container=
			new AnnotationConfigApplicationContext(AppliactionConfig.class);
	
	      container.close();
	
	}

}
