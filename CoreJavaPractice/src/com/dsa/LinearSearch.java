package com.dsa;

public class LinearSearch {

	public static void main(String[] args) {
		int[] arr = { 4, 7, 1, 10, 9 };
		int key = 10;
		boolean status = false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				System.out.println("Element Found at Index : " + i);
				status = true;
				break;
			}
		}
		if (!status) {
			System.out.println("Element Not Found");
		}

	}

}
