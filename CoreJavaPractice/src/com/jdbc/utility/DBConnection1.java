package com.jdbc.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection1 {
	static Connection con=null;
	public static Connection getConnection() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","root");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	

}
