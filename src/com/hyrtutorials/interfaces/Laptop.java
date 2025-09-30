package com.hyrtutorials.interfaces;

public interface Laptop {
	
	public void copy();
	
	public void paste();
	
	public void cut();
	
	public void keyboard();
	
	public default void security() {
		commonCode();
		System.out.println("Laptop security code");
		
	}
	
	public default void audio() {
		commonCode();
		System.out.println("Laptop audio code");
		
	}
	
	private static void commonCode() {
		System.out.println("Commoncode");
	}

}
