package com.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//convert Array to Collection
public class TestCollectionDemo11 {

	public static void main(String[] args) {
		String[] s= {"Govindu","Srikanth","Java"," "};
		
/// 1. Resizable Collection / List (safe for add() and remove())
		ArrayList<String> resizable=new ArrayList<>(Arrays.asList(s));
		resizable.add("git");
		System.out.println(resizable);
		
		List<String> fixed=Arrays.asList(s);
		System.out.println(fixed);
/// 2. Fixed-size List backed by the array (set() works; add/remove fail)
//		java.lang.UnsupportedOperationException
//		fixed.add(0,"Core Java");
		fixed.set(0,"Core Java");
		System.out.println(fixed);
		
/// 3. Unmodifiable List (Java 9+; rejects nulls and all changes)
      
		List<String> Unmodificable=List.of(s);
		System.out.println(Unmodificable);
		
///4. Convert directly to a Set (drops duplicates)
		Set<String> set=new HashSet<>(Arrays.asList(s));
		System.out.println(set);

	}

}
