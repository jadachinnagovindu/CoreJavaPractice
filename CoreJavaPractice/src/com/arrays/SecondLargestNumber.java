package com.arrays;

public class SecondLargestNumber {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		int[] numbers= {10,50,30,90,40};
		int largest=Integer.MIN_VALUE;
		int secondLargest=Integer.MIN_VALUE;
		
		
		for(int number:numbers)
		{
			if(number>largest)
			{
				secondLargest=largest;
				largest=number;
			}
			else if(number>secondLargest && number!=largest)
			{
				secondLargest=number;
			}
		}
		
		System.out.println("Largest Number : "+largest);
		System.out.println("SecondLargest Number  : "+secondLargest);
		
		
		
		System.out.println("Main method Ended");

	}

}
