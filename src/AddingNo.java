
public class AddingNo {
	
	public void addNumbers() {
		int a = 10;
		int b = 20;
		
		System.out.println("Adding local variables: " + (a + b));
	}
	
	void addNumbers(int a, int b) {
		System.out.println("Adding two int parameter values: " + (a + b));
		
	}
	
	static void addNumbers(long a, long b) {
		System.out.println("Adding two long parameter values: " + (a + b));
		
	}
	
	static double addNumbers(double a, double b) {
		System.out.println("Adding two long parameter values: " + (a + b));
		
		return a + b;
	}
	
	public static void main(String[] args) {
		AddingNo ad = new AddingNo();
		ad.addNumbers();
		
		ad.addNumbers(200,300);
				
		addNumbers(250L, 550l);
		
		double result = addNumbers(223.09, 333.05);
		System.out.println("Adding double type numbers: " + result);
	}

}
