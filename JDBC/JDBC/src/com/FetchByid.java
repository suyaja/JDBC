package com;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class FetchByid {
	
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
	System.out.println("Enter Id");
	int id=sc.nextInt();
	
	try {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/matrimony_dp","root" ,"root");
		
		PreparedStatement ps=c.prepareStatement("select * from user where userid =?");
		ps.setInt(1, id);
		
		ResultSet rs=ps.executeQuery();
		
		if(rs.next()) {
			int userid=rs.getInt(1);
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
		else {
			System.out.println("Id not found");
		}
	} catch (Exception e) {
		e.printStackTrace();
		// TODO: handle exception
	}
	}
}

