package com.vedait.corejavaproject.oopsprograms;

public abstract class Bank {
	
	int numberOfBranches = 10;
	static double minimumBalance = 2000.00;
	
	public Bank() {
			System.out.println("abstarct class constructor");
		}
		
	public void bankDetails() {
			System.out.println("This is head of all banks");
		
	}
	
	public abstract void rateOfInterest();	
}

class SBI extends Bank{
	
	@Override
	public void rateOfInterest() {
		System.out.println("SBI bank rate of interest is 8%");
	}
	
}

class Canara extends Bank{
	
	@Override
	public void rateOfInterest() {
		System.out.println("Canara bank rate of interest is 10%");
	}
	
}
