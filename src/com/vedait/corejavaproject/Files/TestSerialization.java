package com.vedait.corejavaproject.Files;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestSerialization {
	
	public static void main(String[] args) throws IOException {
		
		Employee emp = new Employee();
		emp.setId(1);
		emp.setName("Mahesh");
		emp.setAddress("Hyderabad");
		emp.setPassword("12345");
		
		FileOutputStream fos = new FileOutputStream("D:\\JFS\\Employee.txt");
		
		ObjectOutputStream oos = new  ObjectOutputStream(fos);
		
		oos.writeObject(emp);
		
		oos.close();
		fos.close();
		
		System.out.println("inserted");
	}

}
