package core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeeMain {
	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		Employee std = (Employee) ctx.getBean("empl");
		
		System.out.println("Emplyee: " + std.getCode() + " " +std.getEmpname() + " " + std.getSalary() + " "+ std.getAddr().getCity() + " " + std.getAddr().getPincode());
	}
}
