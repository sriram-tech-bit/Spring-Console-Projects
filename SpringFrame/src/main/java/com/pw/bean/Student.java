package com.pw.bean;

public class Student {
       private String sname;
       private Integer sid;
       private Integer sage;
       static {
   		System.out.println("Loading Student.class file by Spring...");
   	}

   	public Student() {
   		System.out.println("Object is created by Spring...");
   	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public void setSid(Integer sid) {
		this.sid = sid;
	}

	public void setSage(Integer sage) {
		this.sage = sage;
	}

	@Override
	public String toString() {
		return "Student [sname=" + sname + ", sid=" + sid + ", sage=" + sage + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

	
	

}
