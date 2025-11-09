package com.dayone;

import java.util.Scanner;

public class count_ofdigits_inNumber {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number:");
		int num = scanner.nextInt();
		System.out.println("While loop - count of digits in "+num+":");
		int count = 0;
		while (num != 0) {
			count++;
			num = num/10;
		}
		scanner.close();
		System.out.println("Count: " + count);
	}

}
