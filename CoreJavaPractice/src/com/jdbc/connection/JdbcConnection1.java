package com.jdbc.connection;

import java.util.Scanner;

import com.jdbc.da.JDBCMethods1;
import com.jdbc.model.Employee;

public class JdbcConnection1 {

	static JDBCMethods1 jdbc = new JDBCMethods1();
	static Employee e1 = new Employee();
	static Scanner s = new Scanner(System.in);

	public static void main(String[] args) {

		while (true) {

			System.out.println("\n--- EMPLOYEE MANAGEMENT SYSTEM ---");
			System.out.println("1. Insert Employee");
			System.out.println("2. Display Employees");
			System.out.println("3. Update Employee");
			System.out.println("4. Delete Employee");
			System.out.println("5. Exit");

			System.out.print("Enter Choice: ");
			int choice = s.nextInt();

			switch (choice) {

			case 1:
				 System.out.print("Enter Employee ID: ");
				    e1.setEmpId(s.nextInt());
				    s.nextLine();

				    System.out.print("Enter Employee Name: ");
				    e1.setEmpName(s.nextLine());

				    System.out.print("Enter Department: ");
				    e1.setDepartment(s.nextLine());

				    System.out.print("Enter Salary: ");
				    e1.setSalary(s.nextDouble());
				JDBCMethods1.insert(e1);
				break;

			case 2:
				JDBCMethods1.select();
				break;

			case 3:
				 System.out.print("Enter Employee ID to Update: ");
			        e1.setEmpId(s.nextInt());
			        s.nextLine();

			        System.out.print("Enter New Employee Name: ");
			        e1.setEmpName(s.nextLine());

			        System.out.print("Enter New Department: ");
			        e1.setDepartment(s.nextLine());

			        System.out.print("Enter New Salary: ");
			        e1.setSalary(s.nextDouble());
				JDBCMethods1.update(e1);
				break;

			case 4:
				System.out.print("Enter Employee ID to Delete: ");
		        e1.setEmpId(s.nextInt());
				JDBCMethods1.delete(e1);
				break;

			case 5:
				System.out.println("Thank You!");
				s.close();
				return;

			default:
				System.out.println("Invalid Choice!");
			}
		}

	}

}
