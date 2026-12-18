package com.strings;

/// Check if one string is a substring of another string. 
/// Input: 'hello world',
/// 'world' Output: True
public class SubStringOfAnotherString {

	public static void main(String[] args) {
		String text = "Hello World";
		String target = "World";
		System.out.println(isSubString(text, target));

	}

	private static boolean isSubString(String text, String target) {
		if (text == null || target == null) {
			return false;
		}
		
		return text.contains(target);
	}

}
