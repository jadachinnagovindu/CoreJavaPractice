package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo10 {

	public static void main(String[] args) {
		Collection<String> str=new ArrayList<>();
		str.add("Chinna");
		str.add("hari");
		str.add("madhav");
		str.add("akhil");
		System.out.println(str);
		String[] s=str.toArray(new String[str.size()]);
		for(String a:s)
		{
			System.out.println(a);
		}
		
		

	}

}
