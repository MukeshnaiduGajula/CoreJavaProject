package com.vedait.corejavaproject.Files;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestDeserialization {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis = new FileInputStream("D:\\JFS\\Employee.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		
		Employee emp = (Employee) ois.readObject();
		
		System.out.println(emp.getId());
		System.out.println(emp.getName());
		System.out.println(emp.getAddress());
		System.out.println(emp.getPassword());

	}

}
