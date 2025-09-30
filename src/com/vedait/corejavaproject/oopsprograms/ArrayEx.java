package com.vedait.corejavaproject.oopsprograms;

public class ArrayEx {

	public static void main(String[] args) {
		int numbers[] = new int[10];
		numbers[0] = 10;
		numbers[1] = 20;
		numbers[2] = 30;
		numbers[3] = 40;
		numbers[4] = 50;
		
		for(int i = 0; i < 10; i++) {
			System.out.println(numbers[i]);
		}
	
		int employeeIds[] = {1,2,3,4,5,6};
		for(int k = 0; k < 6; k++) {
			System.out.println(employeeIds[k]);
		}
	
		byte codes[][] = new byte[3][3];
		codes[0][0] = 100;
		codes[0][1] = 101;
		codes[0][2] = 102;
		
		codes[1][0] = 103;
		codes[1][1] = 104;
		codes[1][2] = 105;
		
		codes[2][0] = 106;
		codes[2][1] = 107;
		codes[2][2] = 108;
		
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				System.out.print(codes[i][j] + " ");
			}
			System.out.println();
		}
	}

}
