package com.veadit.corejavaproject.stringprograms;

public class MultipleCharactersEx {
	
	public static void main(String[] args) {
		
		char ch = 'A';
		
		String s = "VedaIT"; //String literal
		System.out.println(s);
		
		String str = new String("Java");
		System.out.println(str);

		String s1 = "Veda";
		String s2 = "IT";
		
		String s3 = s1.concat(s2); //VedaIT
		System.out.println(s3);
		System.out.println(s1 + s2);

		
		
		}

}
