package com.dayfive_collections;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayList_LinkedList {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Java");
		list.add("Python");
		list.add("Java");
		list.add("C++");

		System.out.println("List: " + list);
		System.out.println("Element at index 1: " + list.get(1));
		System.out.println("Size of list: " + list.size());
		list.remove(1);
		System.out.println("List after removal: " + list);
		System.out.println("--------------------------------------");

		LinkedList<String> linkedList = new LinkedList<String>();
		linkedList.add("Java");
		linkedList.add("Python");
		linkedList.add("Java");
		linkedList.add("C++");
		System.out.println("LinkedList: " + linkedList);
		System.out.println("Element at index 1: " + linkedList.get(1));
		System.out.println("Size of LinkedList: " + linkedList.size());
		linkedList.remove(1);
		System.out.println("LinkedList after removal: " + linkedList);

		// ArrayList stores data in contiguous memory locations, while LinkedList stores
		// data in nodes that are linked using pointers/references.


	}

}
