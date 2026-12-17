package com.strings;
//Check if a string representing game scores is a palindrome.
//Input: 'racecar'
//Output: True
public class IsPolindrome {
	private static boolean isPolindrome(String input) {
		if (input == null) {
			return false;
		}
		int left = 0;
		int right = input.length() - 1;
		while (left > right) {
			int a = Character.toLowerCase(input.charAt(left));
			int b = Character.toLowerCase(input.charAt(right));
			if (a != b) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		String input = "raceCaR";
		System.out.println(isPolindrome(input) ? "True" : "false");

	}

}
