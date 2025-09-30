package com.hyrtutorials.telugu;

import java.io.File;
import java.io.IOException;

public class FileHandling {
	
	public static void main(String[] args) throws IOException {
		File f = new File("D:\\Testfiles\\resume.txt");
		File f2 = new File(f.getParent() +"/resume2.docx");
		f2.createNewFile();
		System.out.println(f.getName());
		System.out.println(f.getAbsolutePath());
		if(f.exists());
			f.delete();
		System.out.println(f.createNewFile());
		System.out.println(f.isHidden());
		System.out.println(f.canWrite());
		f.setWritable(true);	
		System.out.println(f.isFile());
		System.out.println(f.isDirectory());
		
	}

}
