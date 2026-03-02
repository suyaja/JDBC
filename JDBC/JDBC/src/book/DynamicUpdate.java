package book;
import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DynamicUpdate {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	
	String url="jdbc:mysql://localhost:3306/book_db";
	
	try {
		//1)Load or register Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//2)Establish Connection
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","root");// to create a object  of connection
		
		//3)create statement
	
		PreparedStatement ps=c.prepareStatement("update book set id=?,title=?, author=?, published_year=?,avaliable=?,genre=?");// to create a object in Dynamic pre
		
		
		//4)ExecuteQuery
		
	
		
		System.out.println("Enter id");
		int id =sc.nextInt();
		

		System.out.println("Enter title");
		String title =sc.next();
		
		System.out.println("Enter author");
		String author =sc.next();
		
		System.out.println("Enter published_year");
		int published_year =sc.nextInt();
		
		System.out.println("Enter available");
		int avaliable =sc.nextInt();
		
		System.out.println("Enter genre");
		String genre =sc.next();
		
	
		ps.setInt(1,id);
		ps.setString(2, title);
		ps.setString(3,author);
		ps.setInt(4, published_year);
		ps.setInt(5, avaliable);
		ps.setString(6, genre);
		
		
		
		ps.executeUpdate();
		System.out.println("Data Updated");
	
		
	} catch(ClassNotFoundException | SQLException e) {
		e.printStackTrace();
		
		
	}
	
}

}
