package com.collections.map;

public class Employee implements Comparable<Employee>  {
	int empId;
	String empName;
	double EmpSalary;
	
	

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", EmpSalary=" + EmpSalary +  "]";
	}



	public Employee(int empId, String empName, double empSalary) {

		this.empId = empId;
		this.empName = empName;
		this.EmpSalary = empSalary;
	}



	@Override
	public int compareTo(Employee o) {
		if(this.EmpSalary<o.EmpSalary)
		{
			return -1;
		}
		else if(this.EmpSalary>o.EmpSalary)
		{
			return 1;
		}
		else
		{
			
			return 0;
		}
	}

}
