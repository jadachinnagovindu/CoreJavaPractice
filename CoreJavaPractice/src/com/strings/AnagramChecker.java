package com.strings;

import java.util.Arrays;
import java.util.Scanner;

public class AnagramChecker {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String1 : ");
		String s1=sc.next();
		System.out.println("Enter a String2 : ");
		String s2=sc.next();
		System.out.println(isAnagram(s1,s2));

	}

	private static boolean isAnagram(String s1, String s2) {
		
		if(s1.length()!=s2.length())
		{
			return false;
		}
		
		char[] ch=s1.toLowerCase().toCharArray();
		char[] ch1=s2.toLowerCase().toCharArray();
		Arrays.sort(ch);
		Arrays.sort(ch1);
		
		
		
		return Arrays.equals(ch,ch1);
	}

}
