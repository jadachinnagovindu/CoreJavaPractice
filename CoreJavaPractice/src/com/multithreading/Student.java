package com.multithreading;

public class Student extends Thread {
	int stuId;
	String stuName;
	Double attendance;

	public Student(int stuId, String stuName, Double attendance) {
		super();
		this.stuId = stuId;
		this.stuName = stuName;
		this.attendance = attendance;
	}
	@Override
	public void run() {
		System.out.println(stuId +" "+stuName+" "+attendance);
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Student s=new Student(101,"chinna",100.0);
		Student s1=new Student(103,"hari",98.0);
		Student s2=new Student(102,"bala",89.0);
		s.start();
		s1.start();
		s2.start();
		
		
		System.out.println("Main Method Ended");

	}

}