package com.collections.list;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo {

	public static void main(String[] args) {
		System.out.println("Main method Started !!!!!!");
		
		Collection<String> boys=new ArrayList<>();
		boys.add("chinna");
		boys.add("Balakrishna");
		boys.add("Akhil");
		boys.add("Hari");
		boys.add("Madhav");
		boys.add("Sheshagiri");
		boys.add("Gumma");
		
		System.out.println(boys);
		
		Collection<String> girls=new ArrayList<>();
		girls.add("Malliswari");
		girls.add("MiriYamma");
		girls.add("Jyothi");
		
		System.out.println(girls);
		
		Collection<String> students=new ArrayList<>();
		
		students.addAll(boys);
		students.addAll(girls);
		
		System.out.println(students);
		boolean b=students.contains("Chinna");
		System.out.println(b);
		
		
		
		

	}

}
