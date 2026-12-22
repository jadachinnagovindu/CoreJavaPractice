package com.collections.map;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//.Write a Java program to find duplicate values in a HashMap.
public class DuplicateValuesInHashMap {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<>();
		map.put(101, "Java");
		map.put(102, "Python");
		map.put(103, "Java");
		map.put(104, "Spring");
		map.put(105, "Python");
		map.put(106, "Java");
		Set<String> seen=new HashSet<>();
		Set<String> duplicate=new HashSet<>();
		for(String value:map.values())
		{
			if(!seen.add(value))
			{
				duplicate.add(value);
			}
		}
		System.out.println("Duplicate Values "+duplicate);

	}

}
