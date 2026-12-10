package com.exceptions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcConnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
//		1.Load the Driver Class

		Class.forName("com.mysql.cj.jdbc.Driver");

//		2.Establish Connection of DriverManager Info

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/vcube", "root", "root");

//		3.Create the Statement Object

		Statement st = con.createStatement();
		
//		4.Create the ResultSet Execute
		
		String sql="Select * from book";
		ResultSet rs=st.executeQuery(sql);
		
		while(rs.next())
		{
			System.out.print(rs.getString(1)+" ");
			System.out.print(rs.getString(2)+" ");
			System.out.print(rs.getString(3)+" ");
			System.out.println();
			System.out.println("--------------------------------");
		}
		
//		5.Close the Connection
		
		rs.close();
		st.close();
		con.close();

	}

}
