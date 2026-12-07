package com.arrays;

public class ReverseArrayIn_Place {

	public static void main(String[] args) {
		int[] numbers= {10,20,30,40,50};
		int start=0;
		int end=numbers.length-1;
		while(start<end)
		{
			int temp=numbers[start];
			numbers[start]=numbers[end];
			numbers[end]=temp;
			
			start++;
			end--;
		}
		System.out.println("ReverseArray : ");
		for(int number:numbers)
		{
			System.out.print(number+" " );
		}
		
//		for(int i=0;i<numbers.length;i++)
//		{
//			System.out.println(numbers[i]);
//		}

	}

}
