package com.dayone;

import java.util.Scanner;

public class Print_numbers_one_to_n {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("For loop - Print numbers from 1 to N:");
		int n = scanner.nextInt();
		for (int i = 1; i <= n; i++) {
			System.out.println(i);
		}
		scanner.close();
	}

}
