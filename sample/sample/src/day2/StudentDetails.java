package day2;

import java.util.ArrayList;

public class StudentDetails {
	public static void main(String[] args) {
		ArrayList<Student> stu = new ArrayList<>();
		
		stu.add(new Student(53, "satyam"));
		
		
		System.out.println("James Gosling realeased a white paper Saying \"Multiple Inheritance is completely removed in Java\"");
		
		String quote = """ 
				James Gosling said "Multiple inheritance is removed"
				""";
		
		System.out.println(quote);
	}
}
