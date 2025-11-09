package com.dayfive_collections;

import java.util.ArrayList;
import java.util.Collections;

public class Student_ObjectClass {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		Student s1 = new Student(104, 24, "Alice", 'A');
		Student s2 = new Student(105, 21, "Aaron", 'B');
		Student s3 = new Student(101, 22, "Charlie", 'A');
		Student s4 = new Student(103, 22, "Tom", 'A');

		ArrayList<Student> studentList = new ArrayList<Student>();
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);

		for (Student s : studentList) {
			System.out.println(s);

		}

		Collections.sort(studentList);
		System.out.println("\n----------------------------------");
		System.out.println("After Sorting by rollno [Comparable] --");
		for (Student s : studentList) {
			System.out.println(s);

		}
		
		// Sort using Comparator (by name)
		Collections.sort(studentList, new StudentNameComparator());
		System.out.println("\n----------------------------------");
		System.out.println("After Sorting by Name [Comparator] --");
		for (Student s : studentList) {
			System.out.println(s);

		}
		
		
	}

}