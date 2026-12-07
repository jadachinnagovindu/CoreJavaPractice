package com.arrays;

public class TargetSum {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		int[] numbers = { 10, 20, 30, 40, 50 };
		int targetSum = 70;
		for (int i = 0; i < numbers.length; i++) {
			for (int j = i + 1; j < numbers.length; j++) {
				if (numbers[i] + numbers[j] == targetSum) {
					System.out.println(numbers[i] + "+" + numbers[j] + "=" + targetSum);
				}
			}
		}

		System.out.println("Main method Ended");

	}

}
