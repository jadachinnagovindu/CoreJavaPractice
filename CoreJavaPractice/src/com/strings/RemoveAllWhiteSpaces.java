package com.strings;

//Remove all white spaces from a given string.
//Input: 'a b c '
//Output: 'abc'
public class RemoveAllWhiteSpaces {

	public static void main(String[] args) {
		String input = "a b c";
		System.out.println(removeAllWhiteSpaces(input));

	}

	private static String removeAllWhiteSpaces(String input) {
		String result = " ";
		for (int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			if (ch != ' ' && ch != '\t' && ch != '\r' && ch != '\n') {
				result = result + ch;
			}
		}

		return result;
	}

}
