package com.app;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Test {

	public static void main(String[] args) throws ClassNotFoundException, SQLException, IOException {
		//Class.forName("com.mysql.cj.jdbc.Driver");
	    String url="jdbc:mysql://localhost:3306/studentmarks";
	    String name="root";
	    String password="kavitha143@#";
	    File f = new File("D:/Weather app/public/images/weather.webp");

	FileInputStream   fis=new FileInputStream(f);
     Connection con=DriverManager.getConnection(url,name,password);
     String query="insert into Bigdata(name,image)values(?,?)";
     PreparedStatement ps= con.prepareStatement(query);
     ps.setString(1, "sriram");
     ps.setBinaryStream(2, fis);
     ps.executeUpdate();
        ps.close();
        
        con.close();
        fis.close();
        
   


	}

}
