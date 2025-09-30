package com.vedait.corejavaproject.threads;

public class LogoutTask implements Runnable {
	
	@Override
	public void run() {
		System.out.println("thread program executing using Runnable");
		//System.gc();

	}
	
	public static void main(String[] args) {
		LogoutTask t = new LogoutTask();
		//t.start();
		
		Thread th = new Thread(t);
		th.start();
	}

}
