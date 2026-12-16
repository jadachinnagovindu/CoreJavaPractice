package com.collection;

import java.util.ArrayList;
import java.util.Collection;

//Convert Collection into Array
public class TestCollectionDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started !!!!");
		Collection<String> names=new ArrayList<>();
		names.add("Chinna");
		names.add("Rahul");
		names.add("rohit");
		System.out.println(names);
		Object[] obj=names.toArray();
		for(Object o:obj)
		{
			System.out.println(o);
		}
		
		
		System.out.println("main method Ended !!!!");

	}

}
