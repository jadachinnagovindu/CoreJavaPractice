package com.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		Collection<String> names=new ArrayList<>();
		names.add("Srikanth");
		names.add("Rahul");
		names.add("Suryavansi");
		names.add("Jadeja");
		System.out.println(names);
		System.out.println("-----------");
		for(String name:names)
		{
			System.out.println(name);
		}
		System.out.println("-----------------");
		Iterator<String> itr=names.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}

	}

}
