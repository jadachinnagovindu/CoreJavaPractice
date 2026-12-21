package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo4 {

	public static void main(String[] args) {
		List<Integer> nums=new ArrayList<>();
		nums.add(10);
		nums.add(20);
		nums.add(1,30);
		nums.add(50);
		nums.add(0,40);
		nums.add(60);
		System.out.println(nums);
		nums.set(4,100);
		System.out.println(nums);
		nums.remove(1);
		System.out.println(nums);
		System.out.println(nums.indexOf(20));

	}

}
