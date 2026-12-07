package com.arrays;

public class RotateArrayLeftByOnePosition {

	public static void main(String[] args) {
		System.out.println("Main method Stated");
		int[] numbers = { 10, 20, 30, 40, 50 };
		int first = numbers[0];
		for (int i = 0; i < numbers.length - 1; i++) {
			numbers[i] = numbers[i + 1];
		}
		numbers[numbers.length - 1] = first;
		for (int number : numbers) {
			System.out.print(number + " ");
		}
		System.out.println();

		System.out.println("Main method Ended");

	}

}
