package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {

		List<String> l=new ArrayList<>(List.of("A","B","C","B"));
		List<String> l1=new ArrayList<>(List.of("B","D"));
		l.removeAll(l1);
		System.out.println(l);
		l.clear();
		System.out.println(l);
	}

}
