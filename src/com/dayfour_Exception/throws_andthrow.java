package com.dayfour_Exception;

public class throws_andthrow {

	public void divide(int a, int b) throws ArithmeticException {
		if (b == 0) {
			throw new ArithmeticException("Division by zero is not allowed.");
		} else {
			int result = a / b;
			System.out.println("Result: " + result);
		}

	}
	public static void main(String[] args) {
		throws_andthrow obj = new throws_andthrow();
		obj.divide(10, 0);
		}
}
