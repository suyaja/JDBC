package com;
import java.sql.*;
import java.util.*;

import java.sql.DriverManager;

public class Demo {
	
	public static void main(String[] args) {
		try {
			
			// to delete the table
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","root");
			
			Statement s=c.createStatement();
			
			s.execute("drop table book");
			
			System.out.println("tabel deleted");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
