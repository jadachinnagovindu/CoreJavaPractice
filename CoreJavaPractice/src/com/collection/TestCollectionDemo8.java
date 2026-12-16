package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo8 {

	public static void main(String[] args) {
		
		Collection<String> names=new ArrayList<>();
		names.add("Srikanth");
		names.add("Rahul");
		names.add("Rohith");
		names.add("Jadeja");
		names.remove("Jadeja");
		System.out.println(names);
		names.removeAll(names);
		System.out.println(names);
		
		

	}

}
