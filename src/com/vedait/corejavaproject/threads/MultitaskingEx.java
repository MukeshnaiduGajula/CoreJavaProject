package com.vedait.corejavaproject.threads;

public class MultitaskingEx {
	
	public static void generateTable(int number) {
		System.out.println("Thread Execution Started");
		
		synchronized(MultitaskingEx.class) {
		for(int i = 1; i <= 10; i++) {
			System.out.println(number +" * " + i + " = " + (number * i));
		}
	}
		
		System.out.println("Thread Execution Completed");

	}
	
	public static void main(String[] args) {
		Table9 t1 = new Table9();
		Table5 t2 = new Table5();
		Table15 t3 = new Table15();
		
		t1.start();
		t2.start();
		t3.start();

	}

}

class Table9 extends Thread{
	
	@Override
	public void run() {
//		for(int i = 1; i <= 10; i++) {
//			System.out.println("9 * " + i + " = " + (9 * i));
//		}
		
		MultitaskingEx.generateTable(9);
	}
	
}

class Table5 extends Thread{
	
	@Override
	public void run() {
//		for(int i = 1; i <= 10; i++) {
//			System.out.println("5 * " + i + " = " + (5 * i));
//		}
		
		MultitaskingEx.generateTable(5);

	}
	
}

class Table15 extends Thread{
	
	@Override
	public void run() {
//		for(int i = 1; i <= 10; i++) {
//			System.out.println("15 * " + i + " = " + (15 * i));
//		}
		
		MultitaskingEx.generateTable(15);

	}
	
}
