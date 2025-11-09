package com.dayfour_Exception;

public class LoginSystem_Exception extends Exception {
	private static final long serialVersionUID = 1L; // Added to avoid compiler warning

	public LoginSystem_Exception(String message) {
		super(message); // Passes the message to parent Exception class and later used in e.getMessage()
	}

	// Method to validate user name and password
	public static void validateCredentials(String username, String password) throws LoginSystem_Exception {
		if (username == null || password == null) {
			throw new NullPointerException("Username or password cannot be null.");
		}

		if (!username.equals("admin") || !password.equals("password123")) {
			throw new LoginSystem_Exception("Invalid username or password.");
		} else {
			System.out.println("Login successful!");
		}
	}

	public static void main(String[] args) {
		System.out.println("Login System Exception Handling Example --");
		System.out.println("\nScenario 1: Invalid Credentials");
		try {
			validateCredentials("admin", "wrongpassword"); // This will throw an exception
		} catch (LoginSystem_Exception e) {
			System.out.println("Caught exception: " + e.getMessage());
		}

		System.out.println("----------------------------------------");
		System.out.println("Scenario 2: Valid Credentials");
		try {
			validateCredentials("admin", "password123"); // This will pass
		} catch (LoginSystem_Exception e) {
			System.out.println("Caught exception: " + e.getMessage());
		}

		System.out.println("----------------------------------------");
		System.out.println("Scenario 3: Username is null");
		try {
			validateCredentials(null, "password123"); // This will throw null pointer exception
		} catch (LoginSystem_Exception e) {
			System.out.println("Caught exception: " + e.getMessage());
		} catch (NullPointerException e) {
			System.out.println("Caught exception: " + e.getMessage());
		}
	}

}
