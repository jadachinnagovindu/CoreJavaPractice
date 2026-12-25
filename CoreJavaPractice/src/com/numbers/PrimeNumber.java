package com.numbers;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("How many Prime Numbers do you want to print ");
		int n = sc.nextInt();
		for (int i = 0; i <= n; i++) {
			if (isPrime(i)) {
				System.out.println(i);
			}
		}

	}

	private static boolean isPrime(int n) {
	    if (n <= 1) { 
	        return false;
	    }
	    for (int i = 2; i <= n / 2; i++) {
	        if (n % i == 0) {
	            return false; 
	        }
	    }
	    return true;
	}


}
