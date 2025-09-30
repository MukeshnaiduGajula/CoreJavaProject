package Ass;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Normal");
		int arr[] = {1,2,3,4,5,6,7,8,9};
		for(int i = 0; i < 9; i++) {
			System.out.println(arr[i]);
		}
		System.out.println("Reverse");
		for(int i = arr.length - 1; i >= 0; i--) {
			System.out.println(arr[i]);
		}
		
	}

}
