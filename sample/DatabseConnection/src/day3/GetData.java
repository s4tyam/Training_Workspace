package day3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleDriver;

public class GetData {

	public static void main(String[] args) throws SQLException{
		DriverManager.registerDriver(new OracleDriver());
		String url = "jdbc:oracle:thin:@10.33.63.42:1521:xe";
		Connection conn = DriverManager.getConnection(url, "Satyam", "718");
		System.out.println("Database connected successfully");
		
		String insertQry = "insert into student values(?,?,?,?, ?)";
		PreparedStatement pst = conn.prepareStatement(insertQry);
		
		pst.setInt(1, 101);
		pst.setString(2, "Satyam Kumar");
		pst.setInt(3, 90);
		pst.setInt(4, 99);
		pst.setDate(5, null);
		
		int rows = pst.executeUpdate();
		System.out.println(rows);
		
		String getQry = "select * from student";
		pst = conn.prepareStatement(getQry);
		
		ResultSet rs = pst.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString("stdname") + rs.getInt(3) + rs.getInt(4) + rs.getDate(5));
		}
	}

}
