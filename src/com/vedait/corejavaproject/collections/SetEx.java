package com.vedait.corejavaproject.collections;

import java.util.Collection;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import javax.print.DocFlavor.STRING;

public class SetEx {

	public static void main(String[] args) {
		HashSet h = new HashSet(); //16
		h.add(10);
		h.add(25);
		h.add(10);
		h.add("Java");
		
		Iterator itr = h.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println(h.size());
		
		LinkedHashSet<String> names = new LinkedHashSet<String>();
		names.add("Hyderabad");
		names.add("Bangalore");
		names.add("Chennai");
		
		System.out.println("Linked Hash Set Values");
		
		Iterator<String> Cities = names.iterator();
		while(Cities.hasNext()) {
			System.out.println(Cities.next());

		}
		
		System.out.println(names.size());
		System.out.println(names.isEmpty());
		System.out.println(names.contains("Pune"));
		System.out.println(names.getFirst());
		System.out.println(names.getLast());
		System.out.println(names.getClass());
		
		
		TreeSet ts = new TreeSet();
		
		ts.add(15);
		ts.add(1);
		ts.add(2);
		//ts.add("Java");
		
		System.out.println(ts);
		
		System.out.println("Tree Map Example");
		TreeMap t = new TreeMap();
		t.put("Ravi", 1);
		t.put("Ramesh", 2);
		t.put("Abhi", 3);
		t.put("XYZ", 4);
				
		Set<String> keys = t.keySet();
		for(String key : keys) {
			System.out.println(key + "," + t.get(key));
			
		}
		
		System.out.println("Hash Tab");
		
		Hashtable ht = new Hashtable();
		ht.put(50.0, 4);
		ht.put(30.0, 2);
		ht.put(60.0, 3);
		//ht.put(null, 5);
		//ht.put(10.02, null);
		
		Collection<Integer> values = ht.values();
		for (Integer i : values) {
			System.out.println(i);
		}
		
	}
	
}
