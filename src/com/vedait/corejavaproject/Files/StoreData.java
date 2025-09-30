package com.vedait.corejavaproject.Files;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class StoreData {
	
	public static void main(String[] args) throws IOException {
		
//		storeByteData();
		
//		storeCharacterData();
		
		storeAllData();
		
	}
	
	public static void storeByteData() throws IOException{
				
		FileOutputStream fos = new FileOutputStream("D:\\JFS\\JavaFullStack_Batch.txt");
		
		String data = "Java Full Stack Course in VedaIT";
		
		System.out.println(data);
		
		byte bytes[] = data.getBytes();
		
		fos.write(bytes);
		
		fos.close();
	}
	
	public static void storeCharacterData() throws IOException{
		FileWriter fw = new FileWriter("D:\\JFS\\python.txt");
		
		String data = "Python course available in VedaIT";
		
		fw.write(data);
		
		fw.close();
	}
	
	public static void storeAllData() throws IOException{
		PrintWriter pw = new PrintWriter("D:\\JFS\\VedaIT.txt");
		
		pw.write("VedaIT software training institute in KPHB");
		pw.println();
		pw.println("Courses are java, python, devops, .....");
		
		pw.close();
		
	}

}
