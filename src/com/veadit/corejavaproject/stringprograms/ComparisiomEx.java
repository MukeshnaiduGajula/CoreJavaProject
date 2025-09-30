package com.veadit.corejavaproject.stringprograms;

public class ComparisiomEx {

	public static void main(String[] args) {
		String s1 = "abc";
		String s2 = "ABC";
		
		String s3 = "Java";
		String s4 = new String("Java");
		
		String s5 = "Java";
		
		System.out.println(s1.equals(s2));
		
		System.out.println(s1.equalsIgnoreCase(s2));
		
		System.out.println(s1 == s2);
		
		System.out.println(s3 == s4);
		
		System.out.println(s3 == s5);


	}

}
