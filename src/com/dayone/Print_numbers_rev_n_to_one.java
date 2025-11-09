package com.dayone;

import java.util.Scanner;

public class Print_numbers_rev_n_to_one {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("For loop - Print numbers in reverse from N to 1:");
		int n = scanner.nextInt();
		for (int i = n; i >= 1; i--) {
			System.out.println(i);
		}
		scanner.close();

	}

}
