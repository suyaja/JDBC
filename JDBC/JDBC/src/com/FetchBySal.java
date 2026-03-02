package com;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.*;
import java.util.*;
public class FetchBySal {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter starting sal");
		double st=sc.nextDouble();
		
		System.out.println("Enter ending sal");
		double end=sc.nextDouble();
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/matrimony_dp","root" ,"root");
			
			PreparedStatement ps =c.prepareStatement("select * from User where salary between ? and ?");
			
			ps.setDouble(1, st);
			ps.setDouble(2, end);
			
			ResultSet  rs=ps.executeQuery();
			while (rs.next()) {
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
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
