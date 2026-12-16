package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		Collection<String> name=new ArrayList<>();
		name.add("chinna");
		if(name.isEmpty())
		{
			name.add("hari");
			name.add("madhav");
			name.add("akhil");
			
		}
		System.out.println(name);

	}

}
