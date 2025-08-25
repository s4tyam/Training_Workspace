package day3;

import java.sql.*;
import java.util.Scanner;

import oracle.jdbc.driver.OracleDriver;

public class TestDatabase {

	public static void main(String[] args) throws SQLException {
		DriverManager.registerDriver(new OracleDriver());
		String url = "jdbc:oracle:thin:@10.33.63.42:1521:xe";
		Connection conn = DriverManager.getConnection(url, "Satyam", "718");
		System.out.println("Database connected Successfully");
		
		String qry = "insert into customer values(?, ?)";
		PreparedStatement pst = conn.prepareStatement(qry);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id of Customer: ");
		int code = sc.nextInt();
		System.out.println("Enter the name: ");
		String name = sc.next();
		
		pst.setInt(1, code);
		pst.setString(2, name);
		
		int rows = pst.executeUpdate();
		System.out.println("inserted " + rows);
		conn.close();
	}

}
