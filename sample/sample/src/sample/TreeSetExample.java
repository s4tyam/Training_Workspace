package sample;

import java.util.TreeSet;

public class TreeSetExample {
	public static void main(String[] args) {
		TreeSet<String> set = new TreeSet<>();
		set.add("Satyam");
		set.add("Sutherland");
		set.add("abcde");
		set.add("500");
		
		System.out.println(set);
		TreeSet<Employee> empset = new TreeSet<Employee>();
		
		empset.add(new Employee(302, "Satyam Kumar", 50000));
		empset.add(new Employee(456, "Tanchiro", 1000000));
		
		for(Employee emp: empset) {
			System.out.println(emp.getEmpcode() + " " + emp.getEmpname() + " " + emp.getSalary());
		}
	}

}
