package com.arrays;

public class MaximumSumOfTwoAdjacent {

	public static void main(String[] args) {
		int[] arr = { 4, 9, 2, 10, 6, 8 };

		int sum;
		int max = arr[0] + arr[1]; // 4 + 9 = 13
		int maxIndex = 0; 

		for (int i = 0; i < arr.length - 1; i++) {
			sum = arr[i] + arr[i + 1];

			if (sum > max) {
				max = sum;
				maxIndex = i;
			}
		}

		System.out.println("Max Sum: " + max);
		System.out.println("Indexes: " + maxIndex + " and " + (maxIndex + 1));
		System.out.println("Values: " + arr[maxIndex] + " + " + arr[maxIndex + 1] + " = " + max);
	}
}
