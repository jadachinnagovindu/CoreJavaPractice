package com.strings;

import java.util.Locale;

//Convert a string to completely uppercase and completely lowercase.
//Input: 'Hi'
//Output: 'HI', 'hi'
public class CaseConverts {

	public static void main(String[] args) {
		String word="hi";
		String upper=word.toUpperCase(Locale.ROOT);
		String lower=word.toLowerCase(Locale.ROOT);
		System.out.println(upper+", "+lower+" ");

	}

}
