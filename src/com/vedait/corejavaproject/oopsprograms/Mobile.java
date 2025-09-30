package com.vedait.corejavaproject.oopsprograms;

public class Mobile {
	
	int modelNumber = 9988; //non-static variable
	
	public Mobile() {
		this(23000.00);
		
		System.out.println("This is non-parameterized-constructor ");
	}
	
	public Mobile(double mobilePrice) {
		System.out.println("This mobile price is: " + mobilePrice);
		
	}
	
	public void getModelNumber() {
		int modelNumber = 7766; //local-variable
		
		System.out.println(modelNumber);
		
		System.out.println(this.modelNumber);
		
		this.getSoftwareDetails();
	}
	
	public void getSoftwareDetails() {
		System.out.println("This Mobile has android software with latest version" );
	}
	
	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.getModelNumber();
		
		//m.getSoftwareDetails();
		
		//Mobile mb = new Mobile(30000.00);
		
	}

}
