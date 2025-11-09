package com.dayfive_collections;

public class Student implements Comparable<Student> {

	private int rollno, age;
	String name;
	private char grade;

	public Student(int rollno, int age, String name, char grade) {
		this.rollno = rollno;
		this.age = age;
		this.name = name;
		this.grade = grade;
	}

	public String toString() {
		return "Student [rollno=" + rollno + ", age=" + age + ", name=" + name + ", grade=" + grade + "]";
	}

	@Override
	public int compareTo(Student o) {
		if (this.rollno > o.rollno) { 
			return 1; // this object is greater than the other object, Return positive value
		} else if (this.rollno < o.rollno) {
			return -1;
		}
		return 0;
	}

}