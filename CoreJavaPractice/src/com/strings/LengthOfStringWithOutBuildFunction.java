package com.strings;

//Find the length of a string without using built-in length functions.
//Input: 'test'
//Output: 4
public class LengthOfStringWithOutBuildFunction {

	public static void main(String[] args) {
		String input = "chinna";
//		int count=0;
//		for(char c:input.toCharArray())
//		{
//			System.out.print(c+" ");
//			count++;
//		}
//		System.out.println("- Count is : "+count);

		System.out.println(findLength(input));

	}

	private static int findLength(String input) {
		if (input == null) {
			return 0;
		}
		int count = 0;
		try {
			while (true) {
				input.charAt(count);
				count++;
			}
		} catch (StringIndexOutOfBoundsException e) {
			return count;
		}

	}

}
