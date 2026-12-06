package com.arrays;

public class CountPasitiveNegativeAndZero {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		int[] numbers= {10,-20,30,0,-5,40};
		int positive=0;
		int negative=0;
		int zero=0;
		for(int number:numbers)
		{
			if(number>0)
			{
				positive++;
			}
			else if(number<0)
			{
				negative++;
			}
			else
			{
				zero++;
			}
		}
		
		System.out.println("Positive = "+positive);
		System.out.println("Negative = "+negative);
		System.out.println("Zero = "+zero);
		
		
		
		
		System.out.println("Main Method Ended");

	}

}
