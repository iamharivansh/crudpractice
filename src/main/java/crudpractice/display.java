package crudpractice;

import java.sql.*;

public class display {
	
	public static void main(String[] args) {
		
		
		String url = "jdbc:postgresql://localhost:5432/test";
		String user = "postgres";
		String password = "root";
		
		try(Connection conn = DriverManager.getConnection(url,user,password)) {
			
			Class.forName("org.postgresql.Driver");
			
			String sql = "Select * from emp ";
			
			PreparedStatement pstm = conn.prepareStatement(sql);
			
			ResultSet rs = pstm.executeQuery();
			
			while(rs.next()) {
				
				System.out.println(rs.getInt("eid"));
				System.out.println(rs.getString(2));
				System.out.println(rs.getString(3));
				System.out.println(rs.getDouble(4));
			}
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
		
		
	}

}
