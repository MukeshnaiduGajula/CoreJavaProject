package com.veadit.corejavaproject.stringprograms;

public class StoreNameEx {
	
	public static void main(String[] args) {
		String s = new String("Java");// 2 memories 

		StringBuffer sb = new StringBuffer();
		System.out.println(sb);
		
		StringBuffer sb1 = new StringBuffer("VedaIT"); // 1 memory - Heap
		System.out.println(sb1);
		
		System.out.println(sb1.length());
		System.out.println(sb1.capacity()); // 16
		System.out.println(sb1.isEmpty());
		
		sb1.replace(1, 4, "EDA");
		System.out.println(sb1);
		
		sb1.delete(4, 6);
		System.out.println(sb1); //VEDA IT
		
		sb1.append("IT");
		System.out.println(sb1);
		
		StringBuilder stb = new StringBuilder();

	}

}
