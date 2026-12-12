package com.dsa;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60, 70 };
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter an element to find : ");
        int key = sc.nextInt();
        
        int index = binarySearch(arr, key);
        
        if (index != -1) {
            System.out.println("The element found at index : " + index);
        } else {
            System.out.println("Element not found in the array.");
        }
        
        sc.close();
    }

    private static int binarySearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1; 

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (key < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        return -1;
    }
}
