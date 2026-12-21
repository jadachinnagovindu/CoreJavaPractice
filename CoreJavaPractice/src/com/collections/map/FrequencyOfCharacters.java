package com.collections.map;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;

public class FrequencyOfCharacters {

	public static void main(String[] args) {
		String s="hello";
		Map<Character,Integer> map=new Hashtable<>();
		int count=0;
		char [] ch=s.toCharArray();
		for(char c:ch)
		{
			if(map.containsKey(c))
			{
				map.put(c,map.get(c)+1);
			}
			else
			{
				map.put(c,1);
			}
			
		}
		System.out.println(map);
		

	}

}
