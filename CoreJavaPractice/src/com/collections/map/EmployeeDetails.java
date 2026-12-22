package com.collections.map;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeDetails {

	public static void main(String[] args) {
		Employee e1 = new Employee(101, "Govindu", 100000.0);
		Employee e2 = new Employee(102, "Rahul", 25000.0);
		Employee e3 = new Employee(103, "Suresh", 30000.0);
		Employee e4 = new Employee(104, "Kiran", 35000.0);
		Employee e5 = new Employee(105, "Ramesh", 40000.0);
		Employee e6 = new Employee(106, "Arjun", 45000.0);
		Employee e7 = new Employee(107, "Priya", 50000.0);
		Employee e8 = new Employee(108, "Sneha", 55000.0);
		Employee e9 = new Employee(109, "Manoj", 60000.0);
		Employee e10 = new Employee(110, "Vijay", 65000.0);
		
		List<Employee> l=new ArrayList<>();
		l.add(e1);
		l.add(e2);
		l.add(e3);
		l.add(e4);
		l.add(e5);
		l.add(e6);
		l.add(e7);
		l.add(e8);
		l.add(e9);
		l.add(e10);
		
		Collections.sort(l);
	
		for(Employee e:l)
		{
			System.out.println(e);
		}
		
		
	
		
		
		
		
	
		
		

	}

}
