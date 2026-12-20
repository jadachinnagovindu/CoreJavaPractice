package com.arrays;
//Input: 'aabcccccaaa'
//Output: 'a2b1c5a3'
public class RunLengthEncoding {
	public static String compress(String str) {
		if (str == null || str.isEmpty()) {
			return "";
		}

		StringBuilder compressed = new StringBuilder();
		int count = 1;

		for (int i = 0; i < str.length(); i++) {
			if (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1)) {
				count++;
			} else {
				compressed.append(str.charAt(i)).append(count);
				count = 1;
			}
		}

		return compressed.toString();
	}

	public static void main(String[] args) {
		String input = "aabcccccaaa";
		String output = compress(input);
		System.out.println("Output: " + output); // Output: a2b1c5a3
	}
}
