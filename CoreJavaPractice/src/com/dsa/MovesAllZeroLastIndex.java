package com.dsa;

import java.util.Arrays;

public class MovesAllZeroLastIndex {
	    public static void main(String[] args) {
	        int[] arr = {1, 0, 9, 0, 5, 7};
	        int[] result = new int[arr.length]; // Automatically initialized with 0s
	        
	        int index = 0; // Tracks position in the result array
	        
	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] != 0) {
	                result[index] = arr[i];
	                index++;
	            }
	        }
	        
	        System.out.println(Arrays.toString(result)); // Output: [1, 9, 5, 7, 0, 0]
	    }
	}



