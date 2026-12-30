package com.arrays;

public class SumOfPrimaryAndSeconadaryDiagonals {

	public static void main(String[] args) {
		int arr[][] = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		int sum1 = 0;
		int sum2 = 0;
//		for (int i = 0; i < arr.length; i++) {
//
//			for (int j = 0; j < arr.length; j++) {
//				if (arr[i][j] == arr[j][i]) {
//					sum1 += arr[j][i];
//					sum2 += arr[i][j];
//				}
//			}
//
//		}
		
		
//	    for (int i = 0; i < arr.length; i++) {
//
//            for (int j = 0; j < arr.length; j++) {
//
//                if (i == j) {
//                    sum1 += arr[i][j];
//                }
//
//                if (i + j == arr.length - 1) {
//                    sum2 += arr[i][j];
//                }
//            }
//        }
		
		for (int i = 0; i < arr.length; i++) {

            sum1 += arr[i][i];

            sum2 += arr[i][arr.length - 1 - i];
        }
		
		
		
		
		System.out.println("Primary Diagonal Sum = " + sum1);
		System.out.println("Secondary Diagonal Sum = " + sum2);

	}
}
