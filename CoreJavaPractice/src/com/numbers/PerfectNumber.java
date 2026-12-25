package com.numbers;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a Number : ");
		int n=sc.nextInt();
		boolean status=perfectNum(n);
		System.out.println("Number is Perfect :"+status);

	}

	private static boolean perfectNum(int n) {
		boolean status=false;
		int sum=0;
		for(int i=1;i<=n/2;i++)
		{
			if(n%i==0)
			{
				sum+=i;
			}
		}
		if(sum==n)
		{
			status=true;
		}
		return status;
	}

}
