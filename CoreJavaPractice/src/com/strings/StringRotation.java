package com.strings;

public class StringRotation {
	public static boolean isRotation(String s1, String s2) {
		if (s1 == null || s2 == null || 
				s1.length() != s2.length() || s1.isEmpty()) {
			return false;
		}

		String doubled = s1 + s1;

		return doubled.contains(s2);
	}

	public static void main(String[] args) {
		String s1 = "waterbottle";
		String s2 = "erbottlewat";

		System.out.println("Output: " + isRotation(s1, s2)); 
		}
}
