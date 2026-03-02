package com;
import java.util.*;
import java.sql.*;

public class BatchProcessing {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter count");
		int count = sc.nextInt();
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/matrimony_dp","root","root");
			PreparedStatement ps=c.prepareStatement("insert into user values(?,?,?,?,?,?)");
			
			for (int i=1;i<=count;i++) {
				
				System.out.println("Enter id ");
				int id=sc.nextInt();

				System.out.println("Enter name ");
				String name=sc.next();

				System.out.println("Enter age");
				int age=sc.nextInt();

				System.out.println("Enter gender");
				String gender=sc.next();

				System.out.println("Enter maritalstatus");
				String maritalstatus=sc.next();

				System.out.println("Enter salary");
				double salary=sc.nextDouble();
				 
				ps.setInt(1, id);
				ps.setString(2, name);
				ps.setInt(3,age);
				ps.setString(4,gender);
				ps.setString(5, maritalstatus);
				ps.setDouble(6, salary);
				
				ps.addBatch();
			}
			ps.executeBatch();
			System.out.println("Data Inserted");
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
