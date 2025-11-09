package com.daythree_Inheritance;

public class TestmainClass {

	public static void main(String[] args) {

		System.out.println("Employee --");
		Employee e1 = new Employee();
		System.out.println(e1); // e1.toString();
		System.out.println("Total Salary "+ e1.calculateSalary());
		System.out.println("-------------------");

		System.out.println("Manager --");
		Manager m1 = new Manager(102, "Sameer", 30000, 1200, 1300, 4000);
		System.out.println(m1.toString());
		System.out.println("Total Salary " + m1.calculateSalary());
		System.out.println("-------------------");

		System.out.println("Marketing Executive --");
		MarketingExec me1 = new MarketingExec(103, "Aamir", 25000, 1000, 1100, 5000, 10000);
		System.out.println(me1.toString());
		System.out.println("Total Salary " + me1.calculateSalary());
		System.out.println("-------------------");
		
		// Up casting and Down casting Example
		System.out.println("Upcasting and Downcasting Example --");
		System.out.println("Upcasting [Employee Object refers to Manager] --");
		Employee emp;
		emp = new Manager(104, "Ravi", 35000, 1500, 1600, 4500); // Up casting
		System.out.println(emp.toString());
		System.out.println("Total Salary " + emp.calculateSalary());
		System.out.println("-------------------");
		System.out.println("Downcasting [Manager Object refers to Employee] --");
		Manager mgr;
		mgr = (Manager) emp; // Down casting
		System.out.println(mgr.toString());
		System.out.println("Total Salary " + mgr.calculateSalary());
		

	}

}
