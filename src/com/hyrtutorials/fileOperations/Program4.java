package com.hyrtutorials.fileOperations;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Program4 {
	public static void  main(String[] args) throws IOException {
		File file = new File("./sample.txt");
		if(!file.exists())
			file.createNewFile();	
		
		FileReader fr = new FileReader(file);
		FileInputStream fis = new FileInputStream(file);
		InputStreamReader isr = new InputStreamReader(fis);
		BufferedReader br = new BufferedReader(fr);
		String text = new String();
		String line = new String();
		while((line = br.readLine()) != null)
		{
			text += line +"\n";
		}
		System.out.println(text);
		fis.close();
		isr.close();
		fr.close();
		br.close();
	}

}
