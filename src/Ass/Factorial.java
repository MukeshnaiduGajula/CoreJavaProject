package Ass;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 5;
		int[] factorialArray = new int[num + 1];
		
		factorialArray[0] = 1;
        factorialArray[1] = 1;
        
        for(int i = 2; i <=num; i++) {
        	factorialArray[i] = factorialArray[i - 1] * i;
        }
        	
        System.out.println("Factorial of " + num + " is: " + factorialArray[num]);
	}

}
