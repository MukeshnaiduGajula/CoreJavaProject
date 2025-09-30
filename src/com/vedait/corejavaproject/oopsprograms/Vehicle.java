package com.vedait.corejavaproject.oopsprograms;

public class Vehicle {
	
	int Wheels = 2;
	
	public Vehicle() {
		System.out.println("Vehicle class Constructor");
	}
	
	public static void main(String[] args) {
		Car c = new Car();
		c.getCarDetails();
		
		//Vehicle V = new Vehicle();
		
	}
	
	public void speed() {
		
		System.out.println("Vehicle basic speed is 100km/hr");
		
	}

}

class Car extends Vehicle {
	
	int Wheels = 4;
	
	public Car() {
		super();
		
		System.out.println("Car Class Constructor");
	}
	
	public void getCarDetails() {
		System.out.println(Wheels);
		
		System.out.println(super.Wheels);
		
		this.speed();
		
		super.speed();
	}
	
	@Override
	public void speed() {
		
		System.out.println("Car basic speed is 150km/hr");
		
	}
	
}
