package com.vedait.corejavaproject.Files;

import java.io.File;

public class FileEx {
	
	public static void main(String[] args) {
		File f = new File("D:\\JFS\\JavaFullStack_Batch.txt");
		
		System.out.println(f.isFile());
		System.out.println(f.isDirectory());
		
		System.out.println(f.exists());
		System.out.println(f.getPath());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
		
		File files[] = f.listFiles();
		System.out.println(files.length);
		
		for (int i = 0; i < files.length; i++){
			System.out.println(files[i].getName());
		}

	}
}
