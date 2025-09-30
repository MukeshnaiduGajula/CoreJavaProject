package com.vedait.corejavaproject.oopsprograms;

public class TestAbstraction {

	public static void main(String[] args) {
		
		SBI s = new SBI();
		s.rateOfInterest();
		
		Canara c = new Canara();
		c.rateOfInterest();
		
		//Bank b = new Bank();
		
		ColorImpl cl = new ColorImpl();
		cl.redColorData();
		cl.getColorDetails();
	}

}

class ColorImpl implements Color, Red {
	
	@Override
	public void redColorData() {
		System.out.println("Red color interface details");
	}
	
	@Override
	public void getColorDetails() {
		System.out.println("Color interface details");
	}
}