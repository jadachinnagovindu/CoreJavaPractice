package com.arrays;

public class PeakElement {
	private static int findPeakElement(int[] num) {
		int left = 0;
		int right = num.length - 1;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (num[mid] < num[mid + 1]) {
				left = mid + 1;
			} else {
				right = mid;
			}
		}
		return left;

	}

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 1 };
		int peakelement = findPeakElement(num);
		System.out.println("peak :" + num[peakelement] + " (Index " + peakelement + ")");

	}

}
