package com.poc;

import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random rs = new Random();
		int ran = 0;
		String yn = "";
		do {
			ran = rs.nextInt(1, 10);
			boolean guess = false;
			for (int i = 0; i < 3; i++) {
				System.out.println("Enter Guess Number :");
				int g = sc.nextInt();
				if (g < ran && i != 2) {
					System.out.println("Guess Number is Too Low");
				} else if (g > ran && i != 2) {
					System.out.println("Guess Number is Too High");
				} else if (g == ran) {
					System.out.println("You Guessed Correctly !!!");
					guess = true;
					break;
				}
			}
			System.out.println("Game is Over !!");
			if (!guess) {
				System.out.println("Correct Number is !!"+ran);
			}
			System.out.println("Do you want to Continue !!!");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));
		if (yn.equalsIgnoreCase("n")) {
			
			System.out.println("The Game is Close !!");
		}

	}

}
