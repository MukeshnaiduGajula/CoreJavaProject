package Ass;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		addArrayValues();

	}

	private static void addArrayValues() {
		// TODO Auto-generated method stub
		
		int numbers[] = {1,2,3,4,5,6,7,8,9};
		
		int sum = 0;
		
		for(int n = 0; n < numbers.length; n++) {
			sum += numbers[n];			
			
		}
		System.out.println("Sum of the numbers is:" + sum);
		
	}

}
