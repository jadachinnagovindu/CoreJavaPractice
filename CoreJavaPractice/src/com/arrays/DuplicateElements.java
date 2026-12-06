package com.arrays;

public class DuplicateElements {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		int[] numbers= {10,20,30,20,40,10};
		for(int i=0;i<numbers.length;i++)
		{	
			for(int j=i+1;j<numbers.length;j++)
			{
				if(numbers[i]==numbers[j])
				{
					System.out.println("Duplicates = "+numbers[i]);
					break;
				}
			}
		}
		System.out.println("Main method Ended");

	}

}
