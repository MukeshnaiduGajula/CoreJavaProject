package Ass;

public class Check {
	
	public static void main(String[] args) {
		
		containsArray();
		
			
	}

	private static void containsArray() {
		// TODO Auto-generated method stub
		
		int array[] = {10,15,25,35,45};
		int number = 25;
		
		boolean found = false;
		
		for(int i = 0; i < array.length; i++) {
			if(array[i] == number) {
				System.out.println("Value " + number + " found at index: " + i);
				found = true;
				break;
			}
		}
		
		if(!found) {
			 System.out.println("Value " + number + " Not found in the array.");
		}
	}		
}

