package com.arrays;

public class LcmExample {
	public static int findGCD(int a, int b) {
		while (b != 0) {
			int temp = b;
			b = a % b;
			a = temp;
		}
		return a;
	}

	public static int findLCM(int a, int b) {
		if (a == 0 || b == 0) {
			return 0;
		}
		return Math.abs(a * b) / findGCD(a, b);
	}

	public static void main(String[] args) {
		int num1 = 4;
		int num2 = 6;
		System.out.println("Output : " + findLCM(num1, num2));

	}

}
