package Ass;

import java.util.Arrays;

public class Sort {
	public static void main(String[] args) {
		int arr[] = {9,5,2,8,1,3,4,5,6,7,8,9};
		
		Arrays.sort(arr);
		
		System.out.println("Sorted array and first two numbers");
		for(int i = 0; i < 2; i++) {
			System.out.println(arr[i]);
		}
	}

}
