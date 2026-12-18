package com.basics;

import java.util.Scanner;

public class Demo2 {
	Scanner sc=new Scanner(System.in);
	float attendence=sc.nextFloat();
	void corejava(float minattendence)
	{
		
		if(this.attendence>minattendence)
		{
			System.out.println("Good boy Keep it up");
		}
		else
		{
			System.out.println("Warning Message !!!!!");
		}
	}

	public static void main(String[] args) {
		Demo2 d=new Demo2();
		d.corejava(10);
		

	}

}
