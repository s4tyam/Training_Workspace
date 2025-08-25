package sample;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentResults {
	
	public double totalMarks(double subj1, double subj2, double subj3) {
		return subj1 + subj2 + subj3;
	}
	
	public double getAverage(double subj1, double subj2, double subj3) {
		return totalMarks(subj1, subj2, subj3) / 3;
	}
	
	public static boolean cutoff(double subj1, double subj2, double subj3) {
		if(subj1 < 40) return true;
		if(subj2 < 40) return true;
		if(subj3 < 40) return true;
		
		return false;
	}
	
	public static void main(String[] args) {
		ArrayList<Student> studentList = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0 ; i < 3; i++) {
			System.out.println("Enter the detail of Student " + (i + 1));
			System.out.print("Enter Your name");
			String name = sc.next();
			System.out.print("Enter the registration number");
			int regno = sc.nextInt();
			
			System.out.println("Enter the marks of 3 subject");
			double subj1 = sc.nextDouble();
			double subj2 = sc.nextDouble();
			double subj3 = sc.nextDouble();
			
			Student std = new Student();
			
			std.setRegno(regno);
			std.setStudentName(name);
			std.setSubj1(subj1);
			std.setSubj2(subj2);
			std.setSubj3(subj3);
			
			studentList.add(std);
		}
		
		int i =1;
		for(Student std : studentList) {
			double total = std.getSubj1() + std.getSubj2() + std.getSubj3();
			System.out.println("Total marks of student " + i +" is "+total);
			double average = total / 3;
			System.out.println("Average marks of Student is " + average);
			if(cutoff(std.getSubj1(), std.getSubj2(), std.getSubj3())) {
				System.out.println("Fail");
			}else {
				System.out.println("Pass");
			}
			i++;
		}
		
		
	}

}
