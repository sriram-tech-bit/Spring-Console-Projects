package com.app;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Test {

	public static void main(String[] args) throws SQLException, ParseException {
  Scanner sc=new Scanner(System.in);
   System.out.println("enter date like this yy-mm-dd");
   String date=sc.next();
   SimpleDateFormat sf=new SimpleDateFormat("yyyy-MM-dd");
   java.util.Date utildate=sf.parse(date);
   java.sql.Date sqd=new java.sql.Date(utildate.getTime());
  
   System.out.println(sqd);
       String name="root";
		 String password="kavitha143@#";
		 String url="jdbc:mysql://localhost:3306/studentmarks";
	  Connection c= DriverManager.getConnection(url,name,password);
	  
	 // String sqlnonselect="insert into employee(id,peru,adr,dob) values(?,?,?,?)";
	  String select="select peru,id ,dob from employee";
	  PreparedStatement ps=c.prepareStatement(select);
	  /*ps.setInt(1, 2);
	  ps.setString(2, "raju");
	  ps.setString(3, "hyd");
	  ps.setDate(4, sqd);
	    */
	  ResultSet rs=ps.executeQuery();
	
	  
	  while(rs.next()) {
	int id=rs.getInt("id");
	String n=rs.getString("peru");
	Date dob=rs.getDate("dob");
	  SimpleDateFormat sd= new SimpleDateFormat("MM-dd-yyyy");
	             String d =sd.format(dob);
	 System.out.println(id);
	 System.out.println(n);
	 System.out.println(d);
	 
	 
		  
		  
	  }
	   
	    
	
		

	}

}
