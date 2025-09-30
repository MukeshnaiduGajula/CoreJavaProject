package com.vedait.corejavaproject.Exceptions;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class FileCreationEx {

	public static void main(String[] args) {
		m3();

	}
	
	public static void m1() throws FileNotFoundException {
		FileOutputStream fos = new FileOutputStream("");
	}
	
	public static void m2() throws FileNotFoundException{
		m1();
	}
	
	public static void m3() {
		try {
		m2();
		}
		catch (FileNotFoundException e) {
			System.out.println(e);
		}
	}

}
