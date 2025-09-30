package Ass;

public class Fibnocci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 10;
		int[] fibnocci = new int[n];
		
		fibnocci[0] = 0;
		fibnocci[1] = 1;
		
		for(int i = 2; i < n; i++) {
			fibnocci[i] = fibnocci[i - 1] + fibnocci[i - 2];
		}
		
		for(int i = 0; i < n; i++) {
		System.out.println(fibnocci[i] + " ");
		}

	}

}
