package com.sutherland.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sutherland.beans.Employee;

@Service
public class EmployeeService {
	static List<Employee> empList;
	static {
		empList = Arrays.asList((new Employee(302, "Satyam Kumar", 40000)), (new Employee(402, "Sumit", 9000)));
	}
	
	public List<Employee> getEmployeeList() {
		return empList;
	}
}
