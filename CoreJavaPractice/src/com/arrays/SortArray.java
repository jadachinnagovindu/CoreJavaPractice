package com.arrays;

public class SortArray {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		int[] numbers = { 10, 20, 30, 40, 50 };
		boolean sorted = true;

		for (int i = 0; i < numbers.length - 1; i++) {
			if (numbers[i] > numbers[i + 1]) {
				sorted = false;
				break;
			}
		}
		if (sorted) {
			System.out.println("Array is Sorted");
		} else {
			System.out.println("Array is not Sorted");
		}

		System.out.println("Main method Ended");

	}

}
