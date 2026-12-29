package com.arrays;

import java.util.Arrays;

public class SecondLargestDistinctElement {

	public static void main(String[] args) {
		int[] arr = { 10, 5, 20, 8, 20 };
		int largest = arr[0];
		int secondLargest = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] < largest && arr[i] > secondLargest) {
				secondLargest = arr[i];
			}
		}
		System.out.println("========== ARRAY RESULT ==========");
		System.out.println();
		System.out.println("Input Array: " + Arrays.toString(arr));
		System.out.println();
		System.out.println("Largest Element: " + largest);
		System.out.println("Second Largest Distinct Element: " + secondLargest);
		System.out.println();
		System.out.println("==================================");

	}

}
