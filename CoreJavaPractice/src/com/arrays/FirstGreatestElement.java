package com.arrays;

import java.util.Arrays;

public class FirstGreatestElement {

	public static void main(String[] args) {
		int[] arr = { 2, 7, 3, 1, 15, 12 };
		int[] result = new int[arr.length];
//
//		for (int i = 0; i < arr.length; i++) {
//			int x = i + 1;
//			if (x == arr.length) {
//				x = 0;
//			}
//
//			boolean found = false;
//
//			// Check the remaining (arr.length - 1) elements circularly
//			for (int j = 1; j < arr.length; j++) {
//				if (arr[x] > arr[i]) {
//					result[i] = arr[x];
//					found = true;
//					break; // Stop at the FIRST greater element
//				}
//				x++;
//				if (x == arr.length) {
//					x = 0;
//				}
//			}
//
//			// If no greater element was found after a full loop
//			if (!found) {
//				result[i] = -1;
//			}
//		}
//
//		System.out.println("Output: " + Arrays.toString(result));
		
		
//		for(int i=0;i<arr.length;i++)
//		{
//			result[i]=-1;
//			int j=i+1;
//			for(int k=1;k<=arr.length;k++)
//			{
//				if(j==arr.length)
//				{
//					j=0;
//				}
//				if(arr[j]>arr[i])
//				{
//					result[i]=arr[j];
//					break;
//				}
//				j++;
//			}
//		}
//		System.out.println("Output :"+Arrays.toString(result));
//		
		
		
		
		for(int i=0;i<=arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}
}
