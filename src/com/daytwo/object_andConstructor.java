package com.daytwo;

public class object_andConstructor extends addrClass_Parent {
	private int rollno, age;
	private String name;
	private char grade;
	//private addrClass_Parent address; - Not needed as we are using inheritance
	private static int count = 0;

	public object_andConstructor() {
		super("MG Road", "Pune", "Maharashtra", "411001");
		rollno = 100;
		age = 20;
		name = "Sachin";
		grade = 'A';
		count++;
	}

	public object_andConstructor(int rollno, int age, String name, char grade, String street, String city, String state,
			String zipCode) {
		super(street, city, state, zipCode);
		this.rollno = rollno;
		this.age = age;
		this.name = name;
		this.grade = grade;
		count++;
	}

	public char getGrade() // getter
	{
		return grade;
	}

	public void setGrade(char grade) // setter
	{
		this.grade = grade;
	}

	public void printDetails() {
		System.out.println(rollno + " " + age + " " + name + " " + grade + " " + displayAddress());

	}

	public static void main(String[] args) {
		// Object creation using default constructor
		object_andConstructor student1 = new object_andConstructor();
		student1.printDetails();
		student1.setGrade('B'); // changing grade using setter
		student1.printDetails();
		System.out.println("-------------------------------------------------");

		// Object creation using parameterized constructor
		object_andConstructor student2 = new object_andConstructor(102, 19, "Payal", 'B', "Church Street", "Mumbai",
				"Maharashtra", "400001");
		student2.printDetails();
		student2.setGrade('C'); // changing grade using setter
		student2.printDetails();
		System.out.println("-------------------------------------------------");

		object_andConstructor student3 = new object_andConstructor(103, 21, "Alex", 'B', "Brigade Road", "Bangalore",
				"Karnataka", "560001");
		student3.printDetails();
		System.out.println("Using Grade Getter: "+student3.getGrade());
		System.out.println("-------------------------------------------------");

		// Accessing grades using getter
		System.out.println("Student 1 Grade : " + student1.getGrade() + " || Student 2 Grade : " + student2.getGrade()
				+ " || Student 3 Grade : " + student3.getGrade());
		// Total number of objects created
		System.out.println("Count (Number of objects created): " + count);
	}

}
