package com.vedait.corejavaproject.threads;

public class LoginTask extends Thread {
	
	public static void main(String[] args) {
		LoginTask t= new LoginTask(); //New State 
		
		//thread name,thread unique number(id)
		//Thread - 0, 10
		
		t.setName("VedaIT - 1");
		System.out.println(t.getName());
		System.out.println(t.getId());
		
		LoginTask t1 = new LoginTask(); //Thread - 1
		t1.setName("VedaIT - 2");
		System.out.println(t1.getName());
		System.out.println(t1.getId());
		
		System.out.println(t.isDaemon());
		
		t.setDaemon(true);
		
		System.out.println(t.getPriority());
		t.setPriority(1);

		
		if(t.isDaemon()) {
			System.out.println("This program execution starting");
		t.start(); //Runnable State
		t1.start();
		//t1.start();
		}
	}
	
	@Override
	public void run() {
		//java code
		System.out.println("Successfully loged into amazon account");
		
//		try {
//			Thread.sleep(2000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//			System.out.println("exception");

//		} //time should be in milliseconds
		
		System.out.println("Thread Program execution Completed");

	}

}
