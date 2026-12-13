package com.dsa;

import java.util.Scanner;

public class SlidingWindowSum {

	public static void main(String[] args) {
		int[] users = { 10, 20, 30, 40, 50, 60 };
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Window Size : ");
		int days = s.nextInt();
		int windowSum = 0;
		int avg = 0;

		for (int i = 0; i < days; i++) {
			windowSum = windowSum + users[i];
		}
		avg = windowSum + days;
		System.out.println("The First Window Sum is : " + windowSum);
		System.out.println("Avg of First 3 Days : " + avg);
		for (int i = 1; i <= users.length - days; i++) {
			windowSum = windowSum - users[i - 1];
			windowSum = windowSum + users[i + days - 1];
			System.out.println("Total Users visited : " + windowSum);
			avg = windowSum / days;
			System.out.println("Avg is : " + avg);
		}

	}

}
