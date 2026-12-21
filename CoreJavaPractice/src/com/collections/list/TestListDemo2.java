package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo2 {

	public static void main(String[] args) {
		List<String> names=new ArrayList<>();
		names.add("Abhisheik sharma");
		names.add("vaibhav sooryavanshi");
		names.add("SuryaKumarYadav");
		names.add("tilak varma");
		System.out.println(names);
		names.add(2,"axer patel");
		System.out.println(names);
		
	}

}
