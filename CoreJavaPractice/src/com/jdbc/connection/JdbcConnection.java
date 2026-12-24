package com.jdbc.connection;

import com.jdbc.da.JDBCMethods;
import com.jdbc.model.Student;

public class JdbcConnection {
	public static void main(String[] args) {

		JDBCMethods jdbc = new JDBCMethods();
		Student s = new Student();
		s.setStuId(101);
		s.setStuName("chinna");
		s.setMarks(100);

//	        jdbc.insert(s);
	        jdbc.select();

//		jdbc.delete(s);

	}

}
