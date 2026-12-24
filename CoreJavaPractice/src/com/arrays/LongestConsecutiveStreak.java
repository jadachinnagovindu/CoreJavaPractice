package com.arrays;

public class LongestConsecutiveStreak {

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 5, 5, 5, 5, 3, 3};

        int count = 1;    
        int maxCount = 1; 

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                count++;
            } else {
                count = 1; 
            }

            if (count > maxCount) {
                maxCount = count;
            }
        }

        System.out.println("Output: " + maxCount);
    }
}
