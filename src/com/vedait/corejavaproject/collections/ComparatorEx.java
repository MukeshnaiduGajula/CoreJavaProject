package com.vedait.corejavaproject.collections;

import java.util.Comparator;

public class ComparatorEx {
	
		public static Comparator<Student> sortByAddress = new Comparator<Student>() {
		
		@Override
		public int compare(Student o1, Student o2) {
			
			return o1.getAddress().compareTo(o2.getAddress());
			}
		};
		public static Comparator<Student> sortByMarks = new Comparator<Student>() {
			@Override
			public int compare(Student o1, Student o2) {
				if(o1.getMarks() == o2.getMarks()) {
					return 0;
				}else if(o2.getMarks() == o1.getMarks()) {
					return 1;
				}else {
					return -1;
				}
				
		}
	};
}


