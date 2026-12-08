package com.dsa;

import java.util.Arrays;



public class InsertionSort {

    public static void main(String[] args) {
        int[] arr = { 7, 4, 3, 9, 10, 1 };
        int temp = 0;

        for (int i = 1; i < arr.length; i++) {
            temp = arr[i];
            int j = i;

            // Fix 1 & 2: Use square brackets arr[j - 1] and compare with temp
            while (j > 0 && arr[j - 1] > temp) {
                arr[j] = arr[j - 1];
                j = j - 1;
            }

            // Fix 3: Insert temp at index j (not i)
            arr[j] = temp;
        }

        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }
}

 