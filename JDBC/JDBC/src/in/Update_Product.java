package in;
import java.sql.*;
import java.util.*;
public class Update_Product {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter id");
		int product_id =sc.nextInt();
		
		System.out.println("enter name");
		String name=sc.next();
		
		System.out.println("enter description");
		String description=sc.next();
		
		
		System.out.println("enter price");
		double price=sc.nextDouble();
		
		
		System.out.println("quantity");
		int quantity=sc.nextInt();
		
		
	try {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
		
		PreparedStatement ps=c.prepareStatement("update product set name=?,description=?,price=?,quantity=? where product_id=?");
		
		
	
		ps.setString(1, name);
		ps.setString(2, description);
		ps.setDouble(3, price);
		ps.setInt(4, quantity);
		ps.setInt(5, product_id);
		
		ps.executeUpdate();
		System.out.println("Updation Successful");
		
		int rows=ps.executeUpdate();
		
		String displayQuery = "SELECT * FROM product ORDER BY price DESC"; // ASC for ascending
        Statement stmt = c.createStatement();
        ResultSet rs = stmt.executeQuery(displayQuery);

        System.out.println("\n---- All Products (Sorted by Price) ----");
        System.out.printf( "%-10s %-20s %-20s %-10s %-20s%n","ID", "Name", "Description", "Price", "Quantity");
        System.out.println("--------------------------------------------------------------------------");

        while (rs.next()) {
            int id = rs.getInt("product_id");
            String nm = rs.getString("name");
            String desc = rs.getString("description");
            double pr = rs.getDouble("price");
            int qty = rs.getInt("quantity");

            System.out.printf( "%-10s %-20s %-20s %-20s %-10s%n",id, nm, desc, pr, qty);
        }

		
		
		
	} catch (ClassNotFoundException |SQLException e) {
		e.printStackTrace();
		// TODO: handle exception
	}
		
	}

}
