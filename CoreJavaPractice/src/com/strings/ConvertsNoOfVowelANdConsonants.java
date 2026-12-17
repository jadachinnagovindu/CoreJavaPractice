package com.strings;

//Count the number of vowels and consonants in a string 
//representing user records.
//Input: 'hello'
//Output: V: 2, C: 3
public class ConvertsNoOfVowelANdConsonants {

	public static void main(String[] args) {
		String input = "helloWORLD";
		int consonants = 0;
		int vowels = 0;
		for (char ch : input.toLowerCase().toCharArray()) {
			if (ch >= 'a' && ch <= 'z') {
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					vowels++;
				} else {
					consonants++;
				}

			}
		}
		System.out.println("V : " + vowels + ", C : " + consonants);
	}

}
