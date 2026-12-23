package com.jdbc.da;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.jdbc.utility.DBConnection;

public class JDBCMethods {

	public void insert() {

		try {
			Connection con = DBConnection.connection();

			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");

			ps.setInt(1, 101);
			ps.setString(2, "chinna");
			ps.setDouble(3, 98.0);

			int n = ps.executeUpdate();

			if (n > 0) {
				System.out.println("1 row(s) inserted");
			} else {
				System.out.println("Something went wrong!");
			}

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
