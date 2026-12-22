package com.collections.map;

public class Student {
	private int studentId;
	private String studentName;
	private double studentmarks;
	
	
	
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentmarks=" + studentmarks
				+ "]";
	}



	public Student(int studentId, String studentName, double studentmarks) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentmarks = studentmarks;
	}



	public int getStudentId() {
		return studentId;
	}



	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}



	public String getStudentName() {
		return studentName;
	}



	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}



	public double getStudentmarks() {
		return studentmarks;
	}



	public void setStudentmarks(double studentmarks) {
		this.studentmarks = studentmarks;
	}



	



	


	
	

}
