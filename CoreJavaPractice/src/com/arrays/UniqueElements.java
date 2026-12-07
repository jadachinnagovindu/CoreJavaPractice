package com.arrays;

//find the Unique Elements

public class UniqueElements {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		int[] numbers= {10,20,10,30,20,40};
		for(int i=0;i<numbers.length;i++)
		{
			int count=0;
			for(int j=0;j<numbers.length;j++)
			{
				if(numbers[i]==numbers[j])
				{
					count++;
				}
			}
			if(count==1)
			{
				System.out.println("Unique = "+numbers[i]);
			}
		}
		
		
		
		System.out.println("Main method Ended");

	}

}
