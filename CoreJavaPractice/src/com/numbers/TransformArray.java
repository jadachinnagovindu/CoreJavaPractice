package com.numbers;

import java.util.Scanner;

public class TransformArray {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Enter a Size :");
		int n = s.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter Array Elements : ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		int[] arr1 = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {
			if (i == 0) {
				arr1[i] = arr[i] + arr[i + 1];
			} else if (i == arr.length - 1) {
				arr1[i] = arr[i - 1] + arr[i];
			} else {
				arr1[i] = arr[i - 1] + arr[i + 1];
			}
		}
		for (int i = 0; i < arr1.length; i++) {
			System.out.print(arr1[i] + " ");
		}

	}

}
