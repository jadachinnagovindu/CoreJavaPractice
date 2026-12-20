package com.strings;

//Count how many times a specific character appears in a string.
//Input: 'apple', target='p'
//Output: 2
public class CharacterCount {

	public static void main(String[] args) {
		String input="apple";
		char target='p';
		int count=0;
		for(int i=0;i<input.length();i++)
		{
			if(input.charAt(i)==target)
			{
				count++;
			}
		}
		System.out.println("Count :"+count);

	}

}
