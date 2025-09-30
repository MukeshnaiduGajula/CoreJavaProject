package com.vedait.corejavaproject.Exceptions;

public class ExceptionsEx {

	public static void main(String[] args) {
		System.out.println("main method started");
		int a = 10;
		int b = 0;
		
		try {	
		int c = a / b;
		System.out.println("Result is:" + c);
		}			
		catch(ArithmeticException ex) {
			System.err.println("we cannot divide a no by zero, try again");

		}
		
		String s = "abc";
		System.out.println(s);
		try {
		System.out.println(s.charAt(11));
		}
		catch(StringIndexOutOfBoundsException ex) {
			System.err.println("we cant appily method using wrong index no,so enter correct index number");

		}
		
		String s1 = null;
		try {
		System.out.println(s1.length());
		}
		catch(NullPointerException ex) {
			System.out.println("we cant appily method to null value");

		}
		System.out.println("main method execution completed");

	} 

}
