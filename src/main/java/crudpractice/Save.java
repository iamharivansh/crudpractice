package crudpractice;

import java.sql.*;

public class Save {

	public static void main(String[] args) {

		String URL = "jdbc:postgresql://localhost:5432/test";
		String user = "postgres";
		String password = "root";

		// load the Drivers

		try (Connection conn = DriverManager.getConnection(URL, user, password)) {
			Class.forName("org.postgresql.Driver");
			
			// create statement 
			
			String sql = "Insert into emp values(?,?,?,?)";
			
			PreparedStatement pstm = conn.prepareStatement(sql);
			
			pstm.setInt(1, 105);
			pstm.setString(2, "Shiva");
			pstm.setString(3, "shicba");
			pstm.setDouble(4, 52526);
			
		int upd = 	pstm.executeUpdate();
		
		System.out.println(upd+ " Recorde Inserted Successfully");
			
			
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}

	}
}
