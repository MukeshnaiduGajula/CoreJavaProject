package com.vedait.corejavaproject.Exceptions;

public class TestNumberEx {

	public static void main(String[] args) {
		int number = -10;
		
		if(number > 0) {
			System.out.println("the given no is Positive number");
		}
		else {
			throw new AppException("Negative No");
		}

	}

}
