package com.app;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student implements InitializingBean,DisposableBean {
     @Value("90")
	private int id;
    @Value("Raju") 
	private String name;
    
	
    public void toPrint(){
		System.out.println(id);
		System.out.println(name);
		
	}


	@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afterPropertiesSet() throws Exception {
		toPrint();
		
	}
}
