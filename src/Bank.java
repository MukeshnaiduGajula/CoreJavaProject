
public class Bank {

	int numberOfBranches = 100;
	long numberOfManagers = 50;
	static byte numberOfCashiers = 30;
	static double minimumBalance = 2500.00;
	
	public void getBankAddress() {
		System.out.println("Bank Address : KPHB");
	}
	
	public void loanDetails() {
		System.out.println("Bank is providing loan");
	}
	
	public static void main(String args[]) {
		System.out.println(numberOfCashiers);
		System.out.println(minimumBalance);
		
		Bank b = new Bank();
		System.out.println(b.numberOfBranches);
		System.out.println(b.numberOfManagers);
		
		b.getBankAddress();
		b.loanDetails();
	}
}
