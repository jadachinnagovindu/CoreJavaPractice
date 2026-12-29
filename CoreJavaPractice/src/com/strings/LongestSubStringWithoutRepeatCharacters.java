package com.strings;

import java.util.HashSet;

//String str = "abcabcbb";
//Output: 3
public class LongestSubStringWithoutRepeatCharacters {

	public static void main(String[] args) {
		String str = "abcabcbb";
		int maxLength = 0;
		String longest = "";
		for (int i = 0; i < str.length(); i++) {
			HashSet<Character> set = new HashSet<>();
			for (int j = i; j < str.length(); j++) {
				char ch = str.charAt(j);
				if (set.contains(ch)) {
					break;
				}
				set.add(ch);
				int length = j - i + 1;
				if (length > maxLength) {
					maxLength = length;
					longest = str.substring(i, j + 1);
				}

			}
		}
		System.out.println("Longest Substring: " + longest);
		System.out.println("Length: " + maxLength);

	}

}
