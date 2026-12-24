package com.jdbc.utility;

import java.sql.Connection;

import java.sql.DriverManager;

public class DBConnection {

	public static Connection connection() {

	Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager
					.getConnection("jdbc:mysql://localhost:3306/b78", "root", "root");

		} catch (Exception e) {
			 e.printStackTrace();
		}

		return con;
	}
}
