package day2;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

import sample.Employee;

public class StreamApiExample {
	public static void main(String[] args) {
		ArrayList<Employee> emp = new ArrayList<>();
		
		emp.add(new Employee(5, "Satyam Kumar", 4999));
		emp.add(new Employee(12, "Sumit Kumar", 499));
		emp.add(new Employee(29, "Ankit Kumar", 999));
		emp.add(new Employee(31, "Sanchit Kumar", 399));
//		
//		List<Employee> empList = emp.stream().filter((e) -> e.getSalary() > 500).collect(Collectors.toList());
//		
//		empList.forEach((e) -> System.out.println(e.getEmpname() + " " + e.getSalary()));
//		
//		Optional<Employee> empl = emp.stream().filter(e -> e.getSalary() == 4999).findFirst();
//		if(empl.isEmpty()) {
//			System.out.println("Employee does not exit...");
//		}else System.out.println("Name: "+ empl.get().getEmpname() + " Code: " + empl.get().getEmpcode() + "Salary: " + empl.get().getSalary());
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter code to find: ");
		int code = sc.nextInt();
		
//		try {
//			Employee empl = emp.stream().filter(e -> e.getEmpcode() == code).findFirst().orElseThrow(EmployeeNotFoundException());
//		}catch(EmployeeNotFoundException e) {
//			System.out.println(e.getMessage());
//		}
	}

}
