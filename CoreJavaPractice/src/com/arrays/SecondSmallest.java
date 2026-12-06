package com.arrays;

public class SecondSmallest {

	public static void main(String[] args) {
		System.out.println("Main method Started ");
		int[] numbers= {10,50,30,90,40};
		int smallest=Integer.MAX_VALUE;
		int secondSmallest=Integer.MAX_VALUE;
		
		for(int number:numbers)
		{
			if(number<smallest)
			{
				secondSmallest=smallest;
				smallest=number;
			}
			else if(number<secondSmallest && number!=smallest)
			{
				secondSmallest=number;
			}
		}
		
		System.out.println("Smallest number: "+smallest);
		System.out.println("SecondSmallest Number: "+secondSmallest);
		System.out.println("Main method Ended ");
		
	}

}
