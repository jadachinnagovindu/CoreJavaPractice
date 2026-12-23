package com.strings;

public class LongestCommonPrefix {

	public static void main(String[] args) {
		String[] input = { "flower", "flow", "flight" };
		String result = findLongestCommonPrefix(input);
		System.out.println("Output :" + result + "'");
		System.out.println("Length :" + result.length());

	}

	private static String findLongestCommonPrefix(String[] str) {
		if (str == null && str.length == 0) {
			return " ";
		}
		String prefix = str[0];
		for (int i = 1; i < str.length; i++) {
			while (str[i].indexOf(prefix) != 0) {
				prefix = prefix.substring(0, prefix.length() - 1);
				if (prefix.isEmpty()) {
					return " ";
				}
			}
		}
		return prefix;
	}

}
