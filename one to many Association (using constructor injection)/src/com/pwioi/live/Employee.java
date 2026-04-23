package com.pwioi.live;

public class Employee {
	private  int empId;
	private String empName;
	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}
	public int getEmpId() {
		return empId;
	}
	public String getEmpName() {
		return empName;
	}
	
	public String toString() {
		 String str="EmployeeId:"+empId
				 +"\n"+"EmployeeName"+empName;
		 return str;
	}

}
