package com.vedait.corejavaproject.collections;

import java.util.ArrayList;

public class ListEx {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		
		al.add(250);
		
		//Integer i = new Integer(250);
		//al.add(i);
		
		al.add(100);
		al.add("VedaIT");
		
		al.add(110);
		
		ArrayList all = new ArrayList();
		all.add("Java");
		all.add("Spring");
		
		al.addAll(all);
		
		System.out.println(al);
		
		System.out.println(al.get(2));
		
		System.out.println(al.size());
		
		al.set(2, 35);
		
		al.remove(5);

	}

}
