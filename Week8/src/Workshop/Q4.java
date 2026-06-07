package Workshop;
import java.io.*;

public class Q4 {
    public static void main(String[] args) {
        try {
            BufferedInputStream myFile = new BufferedInputStream(new FileInputStream("hello.txt"));
            int ch;
            while ((ch = myFile.read()) != -1) {
                System.out.print((char) ch);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
