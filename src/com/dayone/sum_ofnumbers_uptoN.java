package com.dayone;

import java.util.Scanner;

public class sum_ofnumbers_uptoN {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number:");
		int num = scanner.nextInt();
		System.out.println("While loop - sum of first "+num+" natural numbers:");
		int sum = 0, i = 1;
		while (i <= num) {
			sum += i;
			i++;
		}
		scanner.close();
		System.out.println("Sum: " + sum);
	}

}
