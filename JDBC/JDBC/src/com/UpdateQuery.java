
package com;

import java.sql.*;

public class UpdateQuery {
	public static void main(String[]args) {
		String url="jdbc:mysql://localhost:3306/matrimony_dp";
		
		try {
			//1)Load or register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2)Establish Connection
			Connection c=DriverManager.getConnection(url,"root","root");
			
			//3)create statement
			Statement s=c.createStatement();
			
			//4)ExecuteQuery
			s.executeUpdate("Update user set age=30, salary=20000 where userid=1" );
			
			System.out.print("Data Saved");
			
		} catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			
			
		}
		
	}

}
