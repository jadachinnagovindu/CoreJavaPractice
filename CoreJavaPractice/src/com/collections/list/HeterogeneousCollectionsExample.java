package com.collections.list;

import java.util.ArrayList;
import java.util.Collection;

public class HeterogeneousCollectionsExample {
	public static void main(String[] args) {
		// Creating an ArrayList object using a Collection interface reference
		// Using <Object> allows storing heterogeneous data (Integers, Strings, etc.)
		Collection<Object> items = new ArrayList<>();

		// Adding multiple integers (autoboxed into Integer objects)
		items.add(101);
		items.add(250);
		items.add(500);

		// Adding multiple strings
		items.add("Hyderabad");
		items.add("Java Programming");
		items.add("Collection Interface");

		// Method 1: Displaying the entire collection directly
		System.out.println("Complete Collection: " + items);

		// Method 2: Iterating and displaying each element individually
		System.out.println("\nElements in the Collection:");
		for (Object item : items) {
			System.out.println(item);
		}
	}
}
