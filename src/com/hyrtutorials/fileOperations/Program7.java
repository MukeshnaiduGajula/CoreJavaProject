package com.hyrtutorials.fileOperations;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Program7 {
	public static void  main(String[] args) throws IOException {
		File file = new File("./sample.txt");
//		if(file.exists())
//			file.delete();
//			file.createNewFile();	
			
			String existingText = new String();
			String line = "";
//			while((line = br.readLine()) != null)
				existingText += line +"\n";
			
			String s = "What R U Doing?";
			
			BufferedWriter bw = new BufferedWriter(new FileWriter(file));
			bw.write(existingText + s);
			bw.flush();
			bw.close();
				
	}

}
