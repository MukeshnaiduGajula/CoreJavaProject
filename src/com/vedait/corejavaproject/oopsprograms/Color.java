package com.vedait.corejavaproject.oopsprograms;

public interface Color {
	
	public static final int colorId = 1; //Java Constant
	
	public abstract void getColorDetails();

}

interface Red extends Color {
	double amount = 50.00;
	
	public void redColorData();
	
}