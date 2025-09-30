package com.hyrtutorials.fileOperations;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class Program2 {
	public static void  main(String[] args) throws IOException {
		File file = new File("./sample.txt");
		if(!file.exists())
			file.createNewFile();	
		
		FileInputStream fis = new FileInputStream(file);
		Scanner scanner = new Scanner(fis);
		String text = new String();
		while(scanner.hasNext()) {
			text +=scanner.nextLine() + "\n";
		}
			System.out.println(text);
			fis.close();
		scanner.close();
		
	}

}
