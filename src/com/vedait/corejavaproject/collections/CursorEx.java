package com.vedait.corejavaproject.collections;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;


public class CursorEx {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(100);
		al.add("Java");
		al.add(101.02);
		al.add('A');
		al.add(true);	
		al.add(null);
		al.add(100);
		
		System.out.println("Using for loop");
		for (int i = 0; i < al.size(); i++) {
			System.out.println(al.get(i));
			
		}
		
		System.out.println("Using for-each loop");
		for(Object o : al) {
			System.out.println(o);
			
		}
		
		System.out.println("Using Iterator");
		Iterator itr = al.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());

		}
		
		System.out.println("UsingListIterator, Forward Direction");
		ListIterator li =  al.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());

		}
		System.out.println("UsingListIterator, Backward Direction");
		while(li.hasPrevious()) {
			System.out.println(li.previous());

		}
		
		Vector v = new Vector();
		v.add("Naresh");
		v.add("12");
		v.add("2000.00");
		
		System.out.println("Using Enumeration");
		Enumeration en = v.elements();
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());

		}

	}

}
