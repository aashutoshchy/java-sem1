package Tutorials;

import java.io.*;

public class BufferWriter {	
	
	public static void main(String[] args) {
	
	//Reading a file
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("Hello.txt"));	
			bw.write("This is a new text using BufferedWriter.");
			System.out.print("Done");
			bw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	
	}
}
