package com.dayfour_Exception;

public class ArithmaticException_UnChecked {

	public static void main(String[] args) {

		int a = 10;
		int b = 0;
		int c;
		try {
			c = a / b; // This line will throw ArithmeticException
			System.out.println("Result: " + c);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
			System.out.println("Error: Division by zero is not allowed.");
		}
		System.out.println("----------------------------------------");
		System.out.println("Program continues after exception handling.");

	}

}
