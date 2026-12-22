package com.collections.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//1.Write a Java program to count the frequency of each word 
//in a sentence using HashMap.
public class TestMapDemo1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s=sc.nextLine();
		String[] words=s.toLowerCase().trim().split("\\s+");
		
		Map<String,Integer> map=new HashMap<>();
		for(String word:words)
		{
			map.put(word,map.getOrDefault(word,0)+1);
		}
		for(Map.Entry<String,Integer> entries:map.entrySet())
		{
			System.out.println(entries.getKey()+"-"+entries.getValue());
		}
		
		
		
		
		
	}

}
