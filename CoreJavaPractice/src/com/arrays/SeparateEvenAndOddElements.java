package com.arrays;

public class SeparateEvenAndOddElements {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		int[] numbers = { 10, 15, 20, 25, 30, 35 };
		System.out.println("Even Numbers : ");

		for (int number : numbers) {
			if (number % 2 == 0) {
				System.out.print(  number + " ");
			}
		}
		System.out.println();
		
		System.out.println("Odd Numbers : " );
		for (int number : numbers) {
			if (number % 2 != 0) {
				System.out.print(  number + " ");
			}
		}
		System.out.println();

		System.out.println("Main method Ended");

	}

}
