package com.vedait.corejavaproject.Exceptions;

public class StringValueEx {

	public static void main(String[] args) {
		String s = "abcd";
		try {
			System.out.println(s.length());
			
			System.out.println(s.charAt(10));
			
		}
		catch (NullPointerException | ArrayIndexOutOfBoundsException | ArithmeticException ex) {
			System.out.println(ex.getMessage());
			System.exit(0);
		}
		finally {
			System.out.println("Program Execution Completed");
		}
	}

}
