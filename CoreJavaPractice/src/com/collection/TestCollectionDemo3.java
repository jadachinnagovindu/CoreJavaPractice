package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo3 {

	public static void main(String[] args) {
		Collection<String> boys=new ArrayList<>();
		boys.add("chinna");
		boys.add("hari");
		boys.add("akhil");
		boys.add("balakrishna");
		boys.add("madhav");
		boys.add("Gumma");
		boys.add("sheshagiri");
		System.out.println(boys);
		Collection<String> girls=new ArrayList<>();
		girls.add("malliswari");
		girls.add("miriyamma");
		girls.add("jyothi");
		System.out.println(girls);
		
		Collection<String> students=new ArrayList<>();
		
		students.addAll(boys);
		students.addAll(girls);
		System.out.println(students);
		System.out.println(students.contains("chinna"));
		System.out.println(students.containsAll(boys));
		
		
		

	}

}
