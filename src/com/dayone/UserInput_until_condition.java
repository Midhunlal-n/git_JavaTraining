package com.dayone;

import java.util.Scanner;

public class UserInput_until_condition {

	public static void main(String[] args) {
	
		System.out.println("Do-While loop - user input validation:");
		Scanner scanner = new Scanner(System.in);
		int input;
		do {
			input = scanner.nextInt();
			System.out.println("You entered: " + input);
			if (input == 6) {
				System.out.println("Exiting loop.");
			} else {
				System.out.println("Enter a different number (6 to exit):");
			}
		} while (input != 6);
		scanner.close();
		
	}

	

}
