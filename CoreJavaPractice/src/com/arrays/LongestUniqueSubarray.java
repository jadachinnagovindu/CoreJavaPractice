package com.arrays;

import java.util.HashSet;
import java.util.Set;
//Input:[1,2,3,1,2,4]
//Output:4
//[3,1,2,4]

public class LongestUniqueSubarray {

	public static void main(String[] args) {
		int[] arr= {1,2,3,1,2,4};
		Set<Integer> set=new HashSet<>();
		int left=0,max=0;
		for(int i=0;i<arr.length;i++)
		{
			while(set.contains(arr[i]))
			{
				set.remove(arr[left]);
				left++;
		}
			set.add(arr[i]);
			max=Math.max(max, i-left+1);
		}
		System.out.println(max);
	}

}
