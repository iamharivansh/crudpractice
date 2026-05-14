package crudpractice;

import java.sql.*;

public class Update {
	
	public static void main(String[] args) {
		
		
		String url = "jdbc:postgresql://localhost:5432/test";
		
		String user="postgres";
		
		String password = "root";
		
		
		try(Connection conn = DriverManager.getConnection(url,user,password)) {
			
			
			String sql = "update emp set salary=55000 where eid=105";
			
			Statement stm = conn.createStatement();
			
			int upd = stm.executeUpdate(sql);
			
			
			System.out.println(upd+" Updated Successfull");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
