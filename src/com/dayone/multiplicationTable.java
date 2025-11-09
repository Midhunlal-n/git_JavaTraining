package com.dayone;

import java.util.Scanner;

public class multiplicationTable {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("For loop - multiplication table of a number:");
		int num = scanner.nextInt();
		for (int i = 1; i <= num; i++) {
			System.out.println(i + " x " + num + " = " + i * num);
		}
		scanner.close();
	}

}
