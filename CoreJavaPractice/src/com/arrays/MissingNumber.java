package com.arrays;
//Find the Missing Number
public class MissingNumber {

	public static void main(String[] args) {
		
		int[] numbers= {1,2,3,5};
		int n=5;
		int expetedSum=n*(n+1)/2;
		int actualSum=0;
		for(int number:numbers)
		{
			actualSum+=number;
		}
		
		int missing=expetedSum-actualSum;
		System.out.println("Missing = "+missing);
		

	}

}
