package Ass;

public class Duplicate {

	public static void main(String[] args) {		
		int arr[] =  {1,2,3,2,4,1,5};
		System.out.println("Duplicate no in array");
		
		boolean[] visited = new boolean[arr.length];
		
		for(int i = 0; i < arr.length; i++) {
			if(visited[i]) {
				continue;
			}
			
			boolean isDuplicate = false;
			for(int j = i + 1; j < arr.length; j++) {
				if(arr[i] == arr[j]) {
					isDuplicate = true;
					visited[j] = true;
				}
			}
			if(isDuplicate) {
			System.out.println(arr[i]);
	    	}
		}
	}
	
}
