package com.arrays;

public class ConcatenationOfArray {
	public static void main(String[] args) {
		int[] nums ={1, 4, 1, 2};
		int[] nums1=new int[2*nums.length];
		for(int i=0;i<nums.length;i++)
		{
			nums1[i]=nums[i];
			 nums1[i + nums.length] = nums[i];
		}
		for(int i=0;i<nums1.length;i++)
		{
			System.out.print(nums1[i] +" ");
		}


	}

}
