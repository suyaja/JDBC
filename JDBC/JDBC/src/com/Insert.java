package com;

import java.sql.*;

public class Insert {
public static void main (String[] args) {
	Connection c = null;
	try {
		//1) Load or register Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//2) Establish Connection
		c = DriverManager.getConnection("jdbc:mysql://localhost:3306/matrimony_dp","root","root");
		System.out.println("connection Established");
		
		//3) Create Statement
		Statement s=c.createStatement();
		
		//4)Execute Query
		s.executeUpdate("insert into user values(11,' ram kumar','15','male','unmarried',1000)");
		
		System.out.println("Data  Saved");
		}
	
	
	catch(ClassNotFoundException | SQLException e){
		e.printStackTrace();
		System.out.println("catch block");
		
	}finally {
		try {
			if(c != null) {
				c.close();
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
}
 