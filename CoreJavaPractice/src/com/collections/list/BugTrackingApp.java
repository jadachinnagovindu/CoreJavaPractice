package com.collections.list;

import java.util.ArrayList;
import java.util.Scanner;

public class BugTrackingApp {
	static ArrayList<Bug> bugs = new ArrayList<>();
	static Scanner s = new Scanner(System.in);

	// Add Bug
	static void addBug() {
		System.out.println("Enter Bug Id :");
		int id = s.nextInt();
		for (Bug b : bugs) {
			if (b.bugId == id) {
				System.out.println("bugId Already Exist !!");
				return;
			}
		}
		s.nextLine();
		System.out.println("Enter bug Name : ");
		String name = s.nextLine();
		System.out.println("Enter Priority :");
		String priority = s.nextLine();
		bugs.add(new Bug(id, name, priority));
		System.out.println("Bug Added Successfully!!");

	}

	// DiaplayBug
	static void displayBug() {
		if (bugs.isEmpty()) {
			System.out.println("No bugs Found !");
			return;
		}
		for (Bug b : bugs) {
			System.out.println(b);
		}
	}

	// Remove
	static void removeBug() {
		System.out.println("Enter bug Id to remove ");
		int id = s.nextInt();
		for (Bug b : bugs) {
			if (b.bugId == id) {
				bugs.remove(b);
				System.out.println("Bug Removed Successfully !!");
				return;
			}
		}
		System.out.println("Bug Not Found!!!");

	}

	// updatePriority
	static void updatePriority() {
		System.out.println("Enter big Id : ");
		int id = s.nextInt();
		s.nextLine();
		for (Bug b : bugs) {
			if (b.bugId == id) {
				System.out.println("Enter new Priority : ");
				b.priority = s.nextLine();
				System.out.println("Priority Updated !!");
				return;
			}
		}
		System.out.println("Bug Not Found !!!");
	}

	public static void main(String[] args) {

		while (true) {
			System.out.println("\n------ Bug Tracking System --------");
			System.out.println("1. Add Bug ");
			System.out.println("2. Display Bug ");
			System.out.println("3. Remove Bug ");
			System.out.println("4. UpadateBug ");
			System.out.println("5. Exit ");

			System.out.println("Enter your choice : ");
			int choice = s.nextInt();
			switch (choice) {
			case 1:
				addBug();
				break;
			case 2:
				displayBug();
				break;
			case 3:
				removeBug();
				break;
			case 4:
				updatePriority();
				break;
			case 5:
				System.out.println("Thank You");
				break;
			default:
				System.out.println("Invalid Choice !!");
			}

		}

	}

}