package com.hyrtutorials.exceptionHandling;

public class Program1 {
	
	public static void main(String[] args) {
		System.out.println("Program execution start");
		int fnumber = 9;
		int snumber = 0;
		int result = 0;
		
		try {
			result = fnumber/snumber;
		}
		catch(ArithmeticException ae) {
			System.out.println(ae.getMessage());
			throw ae;
		}
		finally {
			System.out.println("Finally block");
		}
		
		System.out.println("output is"+ result);
		System.out.println("Program execution end");
				
	}
	

}
