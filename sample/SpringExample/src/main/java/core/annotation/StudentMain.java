package core.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentMain {

	public static void main(String[] args) {

		ApplicationContext ctx = new ClassPathXmlApplicationContext("annotationbased.xml");
		Student std = ctx.getBean("student", Student.class);
		
		System.out.println(std.getCode() + " " + std.getStdName() + " " + std.getAddr().getCity() + " " + std.getAddr().getPincode());
	}

}
