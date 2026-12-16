package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		Collection<String> c=new ArrayList<>();
		c.add("A");
		c.add("B");
		System.out.println(c.hashCode());
		Collection<String> c1=new ArrayList<>();
		c1.add("B");
		c1.add("A");
		System.out.println(c1.hashCode());
		System.out.println(c1.equals(c));
		Collection<String> c2=new ArrayList<>();
		c2.add("AB");
		System.out.println(c2.hashCode()); 
		

	}

}
