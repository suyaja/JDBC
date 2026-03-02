package in;
import java.util.*;
import java.sql.*;
public class View_All {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
			PreparedStatement ps = c.prepareStatement("select * from product" );
			ResultSet rs =  ps.executeQuery();
			
			while(rs.next()) {
				int product_id = rs.getInt(1);
				String name = rs.getString(2);
				String description =rs.getString(3);
				double price  = rs.getDouble(4);
				int quantity = rs.getInt(5);
					System.out.println("id:"+product_id);
					System.out.println("Name:"+name);
					System.out.println("Description:"+description);
					System.out.println("price:"+price);
					System.out.println("Quantity:"+quantity);
					System.out.println("--------------------");

					
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
