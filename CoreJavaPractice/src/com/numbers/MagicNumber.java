package com.numbers;

import java.util.Scanner;

public class MagicNumber {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		int num = s.nextInt();
		int original = num;

		while (num > 9) {
			int sum = 0;

			while (num > 0) {
				sum += num % 10;
				num /= 10;
			}

			num = sum;
		}

		if (num == 1) {
			System.out.println(original + " is a Magic number.");
		} else {
			System.out.println(original + " is not a Magic number.");
		}
	}
}
