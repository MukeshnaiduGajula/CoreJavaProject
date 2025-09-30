package Ass;

public class Index {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {25,30,66,88,99,100};
		
		arr[0]= 25;
		arr[1]= 30;
		arr[2]= 66;
		arr[3]= 88;
		arr[4]= 99;
		arr[5]= 100;
		
		for(int i = 0; i < arr.length; i++) {
		System.out.println(arr[i]);
		}
		
		findIndex(arr, 25);
		findIndex(arr, 99);
	}
		
		public static void findIndex(int[] arr, int target) {
			boolean found = false;
			
			for(int i = 0; i < arr.length; i++) {
				if(arr[i] == target) {
					 System.out.println("Value " + target + " found at index: " + i);
		                found = true;
		                break; 
				}
			}
			if(!found) {
				System.out.println("Value " + target + " not found in the array.");
			}	

	}

}
