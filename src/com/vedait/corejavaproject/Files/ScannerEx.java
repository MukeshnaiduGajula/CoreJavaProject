package com.vedait.corejavaproject.Files;

import java.util.Scanner;

public class ScannerEx {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number");
		int n = sc.nextInt(); 
		
		System.out.println(n);
		
		System.out.println("Enter String");
		String str = sc.next();
		System.out.println(str);

	}

}
