package com.daythree_Inheritance;

public class MarketingExec extends Employee {

	double food_allowance;
	double travel_allowance;

	public MarketingExec(int id, String name, double salary, double HRA, double DA, double food_allowance,
			double travel_allowance) {
		super(id, name, salary, HRA, DA);
		this.food_allowance = food_allowance;
		this.travel_allowance = travel_allowance;
	}

	public double calculateSalary() {
		return salary + HRA + DA + food_allowance + travel_allowance;
	}

	public String toString() {
		return id + " " + name + " " + salary + " " + food_allowance + " " + travel_allowance;
	}

}
