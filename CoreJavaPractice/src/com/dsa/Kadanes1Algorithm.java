package com.dsa;

public class Kadanes1Algorithm {

	public static void main(String[] args) {
		int[] nums = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
		maxSubArray(nums);
	}

	private static void maxSubArray(int[] nums) {
		int maxSum = nums[0];
		int currentSum = nums[0];

		int start = 0;
		int end = 0;
		int tempStart = 0;

		for (int i = 1; i < nums.length; i++) {

			if (nums[i] > currentSum + nums[i]) {
				currentSum = nums[i];
				tempStart = i;
			} else {
				currentSum = currentSum + nums[i];
			}

			if (currentSum > maxSum) {
				maxSum = currentSum;
				start = tempStart;
				end = i;
			}
		}

		System.out.println("Sum is : " + maxSum);
		System.out.println("Start Index : " + start + ", End Index : " + end);

		System.out.print("Subarray elements : ");
		for (int i = start; i <= end; i++) {
			System.out.print(nums[i] + " ");
		}
	}
}
