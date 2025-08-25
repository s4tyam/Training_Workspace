package sample;

import java.sql.SQLException;

public class HelloJava {
	
	public static void main(String[] args) throws SQLException {
		double length = 3.5;
		double breadth = 6.5;
		
		double radius = 7.9;
		
		Rectangle rec1 = new Rectangle(length, breadth);
		Circle c1 = new Circle(radius);
		
		rec1.findArea();
		c1.findArea();
	}

}
