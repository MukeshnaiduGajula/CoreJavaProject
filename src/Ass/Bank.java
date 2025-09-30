package Ass;

public class Bank {
	public void getBalance() {
		return;
	}
	
	public static class BankA extends Bank{
		public void getBalance() {
			System.out.println("Amount deposited 1000 in BankA");
		}
		
	}
	
	public static class BankB extends Bank{
		public void getBalance() {
			System.out.println("Amount deposited 1500 in BankB");
		}
	}
	
	public static class BankC extends Bank{
		public void getBalance() {
			System.out.println("Amount deposited 2000 in BankC");
		}
	}
	
	public static void main(String[] args) {
		Bank b = new Bank();
		b.getBalance();
		
		BankA a = new BankA();
		a.getBalance();
		
		BankB bb = new BankB();
		bb.getBalance();
		
		BankC c = new BankC();
		c.getBalance();
	}

}
