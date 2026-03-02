package com;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.*;

public class FetchAll {
	public static void main(String[] args)  {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/matrimony_dp","root","root");
			
			Statement s=c.createStatement();
			
			ResultSet rs=s.executeQuery("select * from user"); 
			
			while(rs.next()) {
				
				int id=rs.getInt(1);
				String name=rs.getString(2);
				double salary=rs.getDouble(6);
				int age=rs.getInt(3);
				String gender=rs.getString("gender");
				String maritalstatus=rs.getString("maritalstatus");
				
				System.out.println("Id =" +id);
				System.out.println("Name =" +name);
				System.out.println("Salary =" +salary);
				System.out.println("Age = "+age);
				System.out.println("Gender  = " +gender);
				System.out.println("maritalstatus = " +maritalstatus);
				System.out.println("-------------------------------");
				}
			
			System.out.println(rs.next());
			System.out.println(rs.next());
			System.out.println(rs.next());
			System.out.println(rs.next());
			System.out.println(rs.next());
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
	             e.printStackTrace();
			// TODO: handle exception
		}
	}

}
