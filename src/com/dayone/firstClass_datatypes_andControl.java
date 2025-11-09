package com.dayone;

public class firstClass_datatypes_andControl {

	public static void main(String[] args) {

		// primitive data types
		int myNum = 5; // Integer (whole number)
		float myFloatNum = 5.99f; // Floating point number
		char myLetter = 'D'; // Character
		boolean myBool = true; // Boolean
		System.out.println("Integer: " + myNum);
		System.out.println("Float: " + myFloatNum);
		System.out.println("Character: " + myLetter);
		System.out.println("Boolean: " + myBool);

		long myLongNum = 15000000000L; // Long - larger whole number
		double myDoubleNum = 19.99d; // Double - larger floating point number
		System.out.println("Long: " + myLongNum);
		System.out.println("Double: " + myDoubleNum);

		// non-primitive data types
		// String is a class in Java
		String myText = "Hello"; // String
		System.out.println("String: " + myText);
		System.out.println("-----------------------------------");

		// control statements - if-else statement / switch

		System.out.println("Checking if a number is odd or even using if-else :");
		int number = 10;
		if (number % 2 == 0) {
			System.out.println(number + " is even.");
		} else {
			System.out.println(number + " is odd.");
		}
		System.out.println("-----------------------------------");

		System.out.println("Largest of three numbers using nested if-else :");
		int a = 10, b = 20, c = 15;
		if (a >= b && a >= c) {
			System.out.println(a + " is the largest number.");
		} else if (b >= a && b >= c) {
			System.out.println(b + " is the largest number.");
		} else {
			System.out.println(c + " is the largest number.");
		}
		System.out.println("-----------------------------------");

		System.out.println("calculator using switch:");
		char operator = '+';
		int num1 = 10, num2 = 5;
		switch (operator) {
		case '+':
			System.out.println("Addition: " + (num1 + num2));
			break;
		case '-':
			System.out.println("Subtraction: " + (num1 - num2));
			break;
		case '*':
			System.out.println("Multiplication: " + (num1 * num2));
			break;
		case '/':
			System.out.println("Division: " + (num1 / num2));
			break;
		default:
			System.out.println("Invalid operator");
		}

		// loops - for, while, do-while	
		System.out.println("-----------------------------------");
		
	}

}
