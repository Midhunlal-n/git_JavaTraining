package com.dayone;

public class Asciivalues_ofChar {
	public static void main(String[] args) {
		char ch;
		System.out.println("Alphabets - ASCII");
		for (ch = 'A'; ch <= 'Z'; ch++) {
			System.out.println(ch + " = " + (int) ch);
		}
		System.out.println("-----------------------------------");
		System.out.println("Alphabets from A to Z");
		for (ch = 'A'; ch <= 'Z'; ch++) {
			System.out.println(ch);
		}
		System.out.println("-----------------------------------");
		System.out.println("Alphabets from Z to A");
		for (ch = 'Z'; ch >= 'A'; ch--) {
			System.out.println(ch);
		}
	}

}
