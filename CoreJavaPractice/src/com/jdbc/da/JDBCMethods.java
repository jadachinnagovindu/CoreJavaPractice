package com.jdbc.da;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbc.model.Student;
import com.jdbc.utility.DBConnection;

public class JDBCMethods {
	static Student s = new Student();
	static Connection con = null;

	public void insert(Student s) {

		try {
			con = DBConnection.connection();

			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");

			ps.setInt(1, s.getStuId());
			ps.setString(2, s.getStuName());
			ps.setDouble(3, s.getMarks());

			int n = ps.executeUpdate();

			if (n > 0) {
				System.out.println(n + " row(s) inserted");
			} else {
				System.out.println("Something went wrong!");
			}

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void select() {
		try {
			con = DBConnection.connection();
			PreparedStatement ps = con.prepareStatement("select * from student");
			ResultSet rs = ps.executeQuery();

			int x = 0;
			while (rs.next()) {
				x++;
				System.out.println(rs.getInt(1) + " ");
				System.out.println(rs.getString(2) + " ");
				System.out.println(rs.getDouble(3) + " ");
			}

			System.out.println(x + "row(s) returned");
		} catch (Exception e) {
			e.getMessage();
		}
	}

	public void delete(Student s) {

		try {
			con = DBConnection.connection();

			PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE stu_id = ?");
			ps.setInt(1, s.getStuId());
			int result = ps.executeUpdate();

			if (result > 0) {
				System.out.println("Student Deleted SuccesssFully");
			} else {
				System.out.println("Student Id Not Found");
			}
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
