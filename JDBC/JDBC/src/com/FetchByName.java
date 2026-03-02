package com;
import java.sql.*;
import java.util.*;
public class FetchByName {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name");
		String name =sc.nextLine();
		
		try {
			
            Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/matrimony_dp","root" ,"root");
			
			PreparedStatement ps =c.prepareStatement("select name,age,salary from User where name like ?");
			
			ps.setString(1, "%" + name+ "%");
			
			ResultSet rs=ps.executeQuery();
			
			while (rs.next()) {
				String name1=rs.getString(1);
				double salary=rs.getDouble(3);
				int age=rs.getInt(2);
				
				
				System.out.println("Name =" +name1);
				System.out.println("Salary =" +salary);
				System.out.println("Age = "+age);
				System.out.println("-------------------------------");
				
				
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
