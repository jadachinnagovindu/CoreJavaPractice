package com.collections.list;

import java.util.Stack;

//1) Write a Java program that uses the Stack class to simulate an 
//undo operation. Push each entered word onto the stack, then remove 
//the most recently entered word using pop(). Display the remaining words.
//Input Words: Java, SQL, HTML
//Undo: 1
//Output : [Java, SQL
public class TestStackDemo2 {

	public static void main(String[] args) {
		Stack<String> ss=new Stack<>();
		ss.push("Java");
		ss.push("SQL");
		ss.push("HTML");
		System.out.println(ss);
		ss.pop();
		System.out.println(ss);
		

	}

}
