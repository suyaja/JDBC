package in;
import java.util.*;
import java.sql.*;
public class Add_Product {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id ");
		int id=sc.nextInt();
		
		System.out.println("Enter name ");
		String name=sc.next();
		
		System.out.println("Enter description ");
		String desc=sc.next();
		
		System.out.println("Enter price");
		Double price=sc.nextDouble();
		
		System.out.println("Enter quantity ");
		String quantity=sc.next();
		
		try {
			
			//load or register Driver 
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Established Connection
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
			
			//Create Statement
			PreparedStatement ps =c.prepareStatement("insert into product values(?,?,?,?,?) ");
			
			//Execute Query
			
			ps.setInt(1,id);
			ps.setString(2,name);
			ps.setString(3, desc);
			ps.setDouble(4, price);
			ps.setString(5,quantity);
		
			 
			ps.executeUpdate();
			System.out.println("data inserted");
			
			
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
	

}
