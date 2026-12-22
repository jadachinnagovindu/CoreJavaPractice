package com.strings;

import java.util.Scanner;

public class ReverseWords {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String s1 = s.nextLine();
		System.out.println(reverseWord(s1));

	}

	private static String reverseWord(String string) {
		String[] words = string.trim().split(("\\s+"));
		StringBuilder sb = new StringBuilder();
		for (int i = words.length - 1; i >= 0; i--) {
			sb.append(words[i]);
			if (i > 0) {
				sb.append(" ");
			}
		}

		return sb.toString();
	}

}
