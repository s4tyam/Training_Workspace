package sample;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListEmployee {
	public static void main(String[] args) {
		ArrayList<Employee> emp = new ArrayList<>();
		
		emp.add(new Employee(5, "Satyam Kumar", 4999));
		emp.add(new Employee(12, "Sumit Kumar", 499));
		emp.add(new Employee(29, "Ankit Kumar", 999));
		
		System.out.println("Salary sort");
		Collections.sort(emp, (e1,e2)->{
			return (int) (e2.getSalary() - e1.getSalary());
		});

		for(Employee emplist: emp) {
			System.out.println(emplist.getEmpname() + " " + emplist.getEmpcode()+ " "+ emplist.getSalary());
		}
        
		System.out.println("Name sort");
		Collections.sort(emp, (e1, e2)->{
			return e1.getEmpname().compareTo(e2.getEmpname());
		});
		
		for(Employee emplist: emp) {
			System.out.println(emplist.getEmpname() + " " + emplist.getEmpcode()+ " "+ emplist.getSalary());
		}
		
		System.out.println("Code sort");
		Collections.sort(emp, (e1, e2) -> {
			return e1.getEmpcode()-e2.getEmpcode() ;
		});

		for(Employee emplist: emp) {
			System.out.println(emplist.getEmpname() + " " + emplist.getEmpcode()+ " "+ emplist.getSalary());
		}
	}
}
