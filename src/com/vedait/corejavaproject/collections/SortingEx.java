package com.vedait.corejavaproject.collections;

import java.util.ArrayList;
import java.util.Collections;

public class SortingEx {

	public static void main(String[] args) {
		ArrayList<String>  courseNames = new ArrayList<String>();
		courseNames.add("Java");
		courseNames.add("Python");
		courseNames.add("C++");
		courseNames.add("C");
		courseNames.add("Database");
		
		Collections.sort(courseNames);
		
		System.out.println(courseNames);
		
		ArrayList<Student> studentsList = new ArrayList<Student>();
		
		studentsList.add(new Student(5, 75, "KBHP"));
		studentsList.add(new Student(1, 85, "Kukatapally"));
		studentsList.add(new Student(6, 95, "KBHP"));
		studentsList.add(new Student(2, 60, "Ameerpet"));
		
		Collections.sort(studentsList, ComparatorEx.sortByMarks);

		System.out.println(studentsList);

	}

}
