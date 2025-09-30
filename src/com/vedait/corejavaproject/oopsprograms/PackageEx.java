package com.vedait.corejavaproject.oopsprograms;

public class PackageEx {
	
	private static int id = 10;
	
	static double price = 2000.00;
	
	protected static long numberOfStudents = 200;
	
	public void getDeatils() {
		System.out.println("pakage example");
	}
	
	public static void main(String[] args) {
		PackageEx ex = new PackageEx();
		ex.getDeatils();
		
		System.out.println(id);
		System.out.println(price);
		System.out.println(numberOfStudents);
		
	}

}
