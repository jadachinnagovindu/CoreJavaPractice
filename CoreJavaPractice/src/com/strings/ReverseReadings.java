package com.strings;

//Reverse a string representing sensor readings in place or 
//create a reversed copy.
//Input: 'abc'
//Output: 'cba'
public class ReverseReadings {

	public static void main(String[] args) {
		String input = "abc";
		System.out.println(reverseWithTwoPointers(input));

	}

	private static String reverseWithTwoPointers(String read) {
		char[] ch = read.toCharArray();
		int left = 0;
		int right = ch.length - 1;

		while (left < right) {
			char temp = ch[left];
			ch[left] = ch[right];
			ch[right] = temp;
			left++;
			right--;

		}

		return new String(ch);
	}

}
