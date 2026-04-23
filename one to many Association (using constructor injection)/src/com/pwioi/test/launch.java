package com.pwioi.test;

import com.pwioi.live.Department;
import com.pwioi.live.Employee;

public class launch {

	public static void main(String[] args) {
		Employee e1=new Employee(1,"Raju");
		Employee e2=new Employee(1,"Ramesh");
		Employee e3=new Employee(1,"Rajesh");
		  Employee arr[]=new Employee[3];
		  arr[0]=e1;
		  arr[1]=e2;
		  arr[2]=e3;
		  Department d=new Department(1,"satya sai hospital","india",arr);
		  System.out.println(d.toString());

	}

}
