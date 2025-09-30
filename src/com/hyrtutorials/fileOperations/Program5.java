package com.hyrtutorials.fileOperations;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Program5 {
	public static void  main(String[] args) throws IOException {
		File file = new File("./sample.txt");
		if(file.exists())
			file.delete();
			file.createNewFile();	
			String s = "hello";
				
		FileOutputStream fos = new FileOutputStream(file);
		for(char ch: s.toCharArray()) {
			fos.write((int)ch);
//		fos.write(72);
//		fos.write(69);
//		fos.write(76);
//		fos.write(76);
//		fos.write(79);
//		fos.flush();
				
		fos.close();
		
		}		
	}

}
