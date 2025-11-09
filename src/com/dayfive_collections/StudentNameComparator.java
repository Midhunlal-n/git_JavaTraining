package com.dayfive_collections;

import java.util.Comparator;

@SuppressWarnings("rawtypes")
public class StudentNameComparator implements Comparator {


	@Override
	public int compare(Object o1, Object o2) {
		Student c1 = (Student) o1;
		Student c2 = (Student) o2;
		return c1.name.compareTo(c2.name); 
		}

}
