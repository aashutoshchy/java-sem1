package Tutorials;

import java.io.*;

public class Main {
	public static void main(String[] args) {
		
		File myFile = new File("Hello.txt");
		
		// Creating file if not exists	
		
		/*
		if(!myFile.exists()) {
			try {
				myFile.createNewFile();
				System.out.print("File Created Successfully.");
				
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		} else {
			System.out.print("File already exists.");
		}
		*/
		
		// some file operation
		
		/*
		if(myFile.exists()) {
			System.out.println("Path of File: " + myFile.getAbsolutePath());
			System.out.println("Can read: " + myFile.canRead());
			System.out.println("Can write: " + myFile.canWrite());
			System.out.println("Size of file: " + myFile.length() + " bytes");
			
		}
		*/
		
		//deleting file
		
		/*
		if(myFile.exists()) {
			myFile.delete();
			System.out.print("File Deleted Successfully!!!");
		} else {
			System.out.print("File not found!!!");
		}
		 */
		
		// writing Files
		
		/*
		try {
			// FileWriter fw = new FileWriter("/Users/ashutoshchaudhary/eclipse-workspace/Week8/Hello.txt");
			
			FileWriter fw = new FileWriter("Hello.txt", true);
//			fw.write("Hello World!!!");
//			fw.write("Konichiwaa!!!");
			
//			fw.append("Namaste!!!");
			
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		*/
		
		
		
		//Reading a file
		try {
			FileReader fr = new FileReader("Hello.txt");
			int i;
			while ((i = fr.read()) != -1) {
				System.out.print((char)i);
			}
			fr.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}	
}
