package Tutorials;
import java.io.*;

public class BufferReaderExample {
	public static void main(String[] args) {
		try {
			BufferedReader br = new BufferedReader(new FileReader("Hello.txt"));
			String line;
			while ((line = br.readLine()) != null ) {
				System.out.print(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
