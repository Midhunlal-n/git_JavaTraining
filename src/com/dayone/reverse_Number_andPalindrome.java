package com.dayone;

import java.util.Scanner;

public class reverse_Number_andPalindrome {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number:");
		int num = scanner.nextInt();
		int original = num;
		System.out.println("While loop - Reverse of " + num + ":");
		int rev = 0;
		while (num != 0) {
			rev = rev * 10 + num % 10;
			num = num / 10;
		}
		System.out.println("Reverse: " + rev);

		if (original == rev) {
			System.out.println(original + " is Palindrome");
		} else {
			System.out.println(original + " is not a Palindrome");

		}
		scanner.close();

	}
}
