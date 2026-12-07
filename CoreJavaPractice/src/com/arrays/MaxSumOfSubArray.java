package com.arrays;

import java.util.Scanner;

public class MaxSumOfSubArray {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		int[] arr = { 1,-1,5,3,9 };
		int maxSum = 0;
		for (int i = 0; i < arr.length; i++) {
			int x = i;
			int sum = 0;
			for (int j = 1; j <= 3; j++) {
				sum += arr[x];
				x++;
				if (x == arr.length) {
					x = 0;
				}
			}
			if (sum > maxSum) {
				maxSum = sum;
			}
		}
		System.out.println("MaxSumOfSubArray : " + maxSum);

		System.out.println("Main Method Ended");

	}

}
