package com.strings;
//Replace all occurrences of a specific character with another character.
//Input: 'test', 't'->'x'
//Output: 'xesx'
public class ReplaceChar {

	public static void main(String[] args) {
		String input="test";
		System.out.println("Input : "+input);
		char target='t';
		char replace='x';
		String result=input.replace(target, replace);
		System.out.println("Output : "+result);
		

	}

}
