package com.vedait.corejavaproject.Files;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

public class ReadData {
		
		public static void main(String[] args) throws IOException {
			
			//readCharacterData();
			readDataByLines();
			
	}
		
		public static void readCharacterData() throws IOException {
FileInputStream fis = new FileInputStream("D:\\JFS\\JavaFullStack_Batch.txt");
			
			int i;
			
			while ((i = fis.read()) != -1)
				System.out.print((char) i);
			
			fis.close();
		}
		
		public static void readDataByLines() throws IOException {
			
			FileReader fr = new FileReader("D:\\JFS\\JavaFullStack_Batch.txt");
			BufferedReader br = new BufferedReader(fr);
			
			String s;
			
			while((s = br.readLine()) != null) {
				System.out.println(s);
			}
			
			br.close();
			fr.close();
		}

}
