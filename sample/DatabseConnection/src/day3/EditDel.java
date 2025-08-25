package day3;

import java.sql.*;

import oracle.jdbc.driver.OracleDriver;

public class EditDel {

	public static void main(String[] args) throws SQLException {
		DriverManager.registerDriver(new OracleDriver());
		String url = "jdbc:oracle:thin:@10.33.63.42:1521:xe";
		Connection conn = DriverManager.getConnection(url, "Satyam", "718");
		System.out.println("Database connected successfully");
		
		String editQuery = "update student set stdName = ?, subj1=? where regNo = ?";
		PreparedStatement pst = conn.prepareStatement(editQuery);
		
		pst.setString(1, "Satyam Kumar");
		pst.setInt(2, 89);
		pst.setInt(3, 1);
		
		int rows = pst.executeUpdate();
		if(rows > 0) {
			System.out.println("updated " + rows);
		}else System.out.println("not-updated " + rows);
		
		String delqry = "delete from student where regNo=?";
		pst = conn.prepareStatement(delqry);
		
		pst.setInt(1, 1);
		rows = pst.executeUpdate();
		if(rows > 0) {
			System.out.println("deleted " + rows);
		}else System.out.println("not-deleted " + rows);
	}

}
