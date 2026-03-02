package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete {
	public static void main(String[] args) {
		
		String url="jdbc:mysql://localhost:3306/matrimony_dp";
		
		try {
			//1) load or register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2)Establish connection
			Connection c=DriverManager.getConnection(url,"root","root");
			
			//3)create statement
			Statement s=c.createStatement();
			
			//4) Execute Statement
			s.executeUpdate("delete from user where userid=1");
			System.out.println("Data Deleted");
		}
		catch(ClassNotFoundException | SQLException e){
			e.printStackTrace();
			
		}

	}

		
}
	
