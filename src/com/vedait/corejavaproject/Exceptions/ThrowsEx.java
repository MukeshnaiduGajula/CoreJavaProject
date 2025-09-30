package com.vedait.corejavaproject.Exceptions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ThrowsEx {

	public static void main(String[] args) {
		try {
			m1();
		}
		catch(FileNotFoundException ex) {
			ex.printStackTrace();
		}
		
	}
	
	public static void m1() throws FileNotFoundException {
		m2();
		
	}
	
	public static void m2() throws FileNotFoundException {
		m3();
		
	}
	
	public static void m3() throws FileNotFoundException {
		FileInputStream fis = new FileInputStream("");
		
	}

}
