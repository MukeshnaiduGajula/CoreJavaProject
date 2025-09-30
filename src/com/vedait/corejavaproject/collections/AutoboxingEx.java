package com.vedait.corejavaproject.collections;

public class AutoboxingEx {
	
	public static void main(String[] args) {
		int i = 10;
		
		Integer in = new Integer(i); //Before 1.5 version
		
		Integer n = i; //Autoboxing
		
		Long number = new Long(100L); //Before 1.5 version
		
		long k = number; //AutoUnboxing
	}
	

}
