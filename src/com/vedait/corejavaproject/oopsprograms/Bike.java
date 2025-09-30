package com.vedait.corejavaproject.oopsprograms;

public final class Bike {
	
	final static int wheels = 2;
	
	public static void main(String[] args) {
		System.out.println(wheels);
		
		// wheels = 4;
		System.out.println(wheels);
	}
	
	public final void indicators() {
		System.out.println("Bike should have only 2 indicators");
	}

}

// class Yamaha extends Bike {
	
	// @Override
	// public void indicators() {
		//System.out.println("Yamaha Bike should have 3 indicators, 1 is yellow and 2 is red");
	// }
//}
