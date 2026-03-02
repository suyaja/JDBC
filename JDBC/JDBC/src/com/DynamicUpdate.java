package com;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;
public class DynamicUpdate {

	
	public static void main(String[]args) {
		String url="jdbc:mysql://localhost:3306/matrimony_dp";
		
		try {
			//1)Load or register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2)Establish Connection
			Connection c=DriverManager.getConnection(url,"root","root");// to create a object  of connection
			
			//3)create statement
		
			PreparedStatement ps=c.prepareStatement("update user set age=?, salary=?, maritalstatus=?  where userid=?");// to create a object in Dynamic pre
			
			
			//4)ExecuteQuery
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter age");
			int age =sc.nextInt();
			

			System.out.println("Enter id");
			int id =sc.nextInt();
			
			System.out.println("Enter salary");
			double salary =sc.nextInt();
			
			System.out.println("Enter maritalstatus");
			String maritalstatus =sc.next();
			
			
			
			
			ps.setInt(1, age);
		
			ps.setInt(4,id);
	
			ps.setDouble(2, salary);

			ps.setString(3, maritalstatus);
			
			
			
			ps.executeUpdate();
			System.out.println("Data Updated");
			
			
		} catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			
			
		}
		
	}
}
