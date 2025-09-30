package com.vedait.corejavaproject.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class Test {

	public static void main(String[] args) {
		ArrayList<Student> al = new ArrayList<Student>();
		al.add(null);
		
		Student s = new Student(1, 75, "Hyderabad");
		al.add(s);
		
		System.out.println(al.size());
		
		Iterator<Student> students = al.iterator();
		
		while(students.hasNext()) {
			System.out.println(students.next());

		}

	}

}
