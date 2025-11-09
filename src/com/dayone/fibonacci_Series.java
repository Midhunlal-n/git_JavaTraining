package com.dayone;

import java.util.Scanner;

public class fibonacci_Series {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number:");
		int num = scanner.nextInt();
		System.out.println("While loop - Fibonacci Series for " + num + ":");
		int a = 0, b = 1, next;
		int count = 1;
		while (count <= num) {
			System.out.println(a + " ");
			next = a + b;
			a = b;
			b = next;
			count++;
		}
		scanner.close();
	}

}
