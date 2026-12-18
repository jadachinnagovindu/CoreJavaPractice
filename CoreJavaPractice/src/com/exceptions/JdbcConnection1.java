package com.exceptions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcConnection1 {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager
	.getConnection("jdbc:mysql://localhost:3306/vcube","root","root");
			Statement st=con.createStatement();
			int n=st.executeUpdate
					("insert into student1 values(1,'chinna',82.0)");
			if(n>0)
			{
				System.out.println("1row(s) inserted ");
			}
			
			else {
				System.out.println("Something Went Wrong ");
			}
			st.close();
			con.close();
			
			
		}
		catch(ClassNotFoundException e)
		{
			System.out.println(e.getMessage());
		}
		catch(SQLException e)
		{
			System.out.println(e.getMessage());
		}
		

	}

}
