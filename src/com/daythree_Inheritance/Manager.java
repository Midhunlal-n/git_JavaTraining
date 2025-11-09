package com.daythree_Inheritance;

public class Manager extends Employee {

	double food_allowance;

	public Manager(int id, String name, double salary, double HRA, double DA, double food_allowance) {
		super(id, name, salary, HRA, DA);
		this.food_allowance = food_allowance;
	}

	public double calculateSalary() {
		return salary + HRA + DA + food_allowance;
	}

	public String toString() {
		return id + " " + name + " " + salary + " " + food_allowance;
	}
}