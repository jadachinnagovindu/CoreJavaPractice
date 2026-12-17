package com.collections.list;

import java.util.Stack;

//Write a Java program to check if a given string of brackets 
//(), {}, [] is valid using a Stack.
//Push opening brackets into the stack 
//and pop when a matching closing bracket is found.
//If stack is empty at the end, print true, otherwise print false.
public class TestStackDemo1 {

	public static void main(String[] args) {

		String s = "{([])}";
		System.out.println(isValid(s));

	}

	private static boolean isValid(String s) {

		Stack<Character> stack = new Stack<>();

		for (char ch : s.toCharArray()) {
			if (ch == '(' || ch == '[' || ch == '{') {
				stack.push(ch);
			} else if (ch == ')' || ch == ']' || ch == '}') {
				if (stack.isEmpty()) {
					return true;
				}
			}
			 char top = stack.pop();
             if ((ch == ')' && top != '(')
                     || (ch == '}' && top != '{')
                     || (ch == ']' && top != '[')) {
                 return false;
             }

		}

		return stack.isEmpty();
	}

}
