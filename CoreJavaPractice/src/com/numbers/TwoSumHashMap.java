package com.numbers;
import java.util.HashMap;
public class TwoSumHashMap {
	public static void main(String[] args) {
		int[] arr = { 2, 7, 11, 15, 4, 6, 3, 4 };
		int target = 7;
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < arr.length; i++) {
			int complement = target - arr[i];
			if (map.containsKey(complement)) {
				int index = map.get(complement);
				System.out.println("Pair found: " + complement + ", " + arr[i]);
				System.out.println("Indices: " + index + ", " + i);
				return;
			}
			map.put(arr[i], i);
		}
	}
}