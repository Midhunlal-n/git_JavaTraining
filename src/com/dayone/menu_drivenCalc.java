package com.dayone;

import java.util.Scanner;

public class menu_drivenCalc {
	public static void main(String[] args) {
		char choice;
		Scanner scanner = new Scanner(System.in);
		do {
			System.out.println("Enter first number:");
			int a = scanner.nextInt();
			System.out.println("Enter second number:");
			int b = scanner.nextInt();
			System.out.println("Enter operator +-*/:");
			char op = scanner.next().charAt(0);

			switch (op) {
			case '+':
				System.out.println("Addition: " + (a + b));
				break;
			case '-':
				System.out.println("Subtraction: " + (a - b));
				break;
			case '*':
				System.out.println("Multiplication: " + (a * b));
				break;
			case '/':
				System.out.println("Division: " + (a / b));
				break;
			default:
				System.out.println("Invalid operator");
			}
			System.out.println("Do you want to continue(y/Y):");
			choice = scanner.next().charAt(0);

		} while (choice == 'y' || choice == 'Y');
		scanner.close();

	}

}
