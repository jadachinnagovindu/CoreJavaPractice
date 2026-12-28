package com.jdbc.da;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbc.model.Employee;
import com.jdbc.utility.DBConnection1;

public class JDBCMethods1 {
	static Employee e = new Employee();
	static Connection con = null;

	public static void insert(Employee e1) {
		try {
			con = DBConnection1.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into employee values(?,?,?,?)");
			ps.setInt(1, e1.getEmpId());
			ps.setString(2, e1.getEmpName());
			ps.setString(3, e1.getDepartment());
			ps.setDouble(4, e1.getSalary());
			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println(n + "row(s) inserted ");
			} else {
				System.out.println("Something went wrong !");
			}
			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void select() {
		try {
			con = DBConnection1.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from employee");
			ResultSet rs = ps.executeQuery();
			System.out.println("\n========== EMPLOYEE DETAILS ==========");

			System.out.printf("%-10s %-15s %-15s %-12s%n", "ID", "NAME", "DEPARTMENT", "SALARY");

			System.out.println("-----------------------------------------------");

			int count = 0;

			while (rs.next()) {

				System.out.printf("%-10d %-15s %-15s %-12.2f%n", rs.getInt(1), rs.getString(2), rs.getString(3),
						rs.getDouble(4));

				count++;
			}

			System.out.println("-----------------------------------------------");
			System.out.println("Total Employees: " + count);
			rs.close();
			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void delete(Employee e1) {
		try {
			con = DBConnection1.getConnection();
			PreparedStatement ps = con.prepareCall("delete from employee where id=?");
			ps.setInt(1, e1.getEmpId());
			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println(result + "Employee Deleted Successfully !");
			} else {
				System.out.println("Employee Not Found !!");
			}
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void update(Employee e1) {
		try {
			con = DBConnection1.getConnection();
			PreparedStatement ps = con
					.prepareStatement("UPDATE employee SET name=?, department=?, salary=? WHERE id=?");
			ps.setString(1, e1.getEmpName());
			ps.setString(2, e1.getDepartment());
			ps.setDouble(3, e1.getSalary());
			ps.setInt(4, e1.getEmpId());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println(rows + "Employee Updated Successfully !");
			} else {
				System.out.println("Employee not Found !");
			}
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
