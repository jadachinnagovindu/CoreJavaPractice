package com.arrays;

public class DifferenceBetweenMaxAndMin {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		int[] numbers = { 10, 50, 30, 90, 40 };
		int max = numbers[0];
		int min = numbers[0];
		for (int i = 0; i < numbers.length - 1; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
			}
			if (numbers[i] < min) {
				min = numbers[i];
			}
		}
		int difference = max - min;
		System.out.println("Diffrence Between Max and Min is : " + difference);

		System.out.println("Main method Ended");

	}

}
