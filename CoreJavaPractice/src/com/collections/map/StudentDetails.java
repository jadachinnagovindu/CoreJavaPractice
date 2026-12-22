package com.collections.map;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentDetails {

	public static void main(String[] args) {

		Student s1 = new Student(1, "Govindu", 100);
		Student s2 = new Student(2, "Rahul", 85);
		Student s3 = new Student(3, "Suresh", 90);
		Student s4 = new Student(4, "Kiran", 75);
		Student s5 = new Student(5, "Ramesh", 80);
		Student s6 = new Student(6, "Arjun", 95);
		Student s7 = new Student(7, "Priya", 88);
		Student s8 = new Student(8, "Sneha", 92);
		Student s9 = new Student(9, "Manoj", 70);
		Student s10 = new Student(10, "Vijay", 98);
		
		Comparator<Student> c = new Comparator<>() {

			   @Override
			    public int compare(Student o1, Student o2) {
			        return Double.compare(
			            o1.getStudentmarks(),
			            o2.getStudentmarks()
			        );
			    }
			};
			

		List<Student> l = new ArrayList<>();
		l.add(s1);
		l.add(s2);
		l.add(s3);
		l.add(s4);
		l.add(s5);
		l.add(s6);
		l.add(s7);
		l.add(s8);
		l.add(s9);
		l.add(s10);
		
		
		l.sort(c);

		for (Student stu : l) {
		    System.out.println(stu);
		}

	}

}
