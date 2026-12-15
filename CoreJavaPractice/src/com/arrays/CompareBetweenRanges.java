package com.arrays;

public class CompareBetweenRanges {

	public static void main(String[] args) {
		int[][] arr = { { 1, 3 }, { 2, 5 }, { 1, 9 }, { 5, 6 } };

		for (int i = 0; i < arr.length; i++) {
			int c = 0;
			int start = arr[i][0];
			int end = arr[i][1];

			for (int j = 0; j < arr.length; j++) {
				if (i != j && start >= arr[j][0] && end <= arr[j][1]) 
				{
					c=1;
					break;
				}
			}
			System.out.println(c);

		}

	}
}
