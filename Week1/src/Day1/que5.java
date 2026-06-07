package Day1;
import java.util.Scanner;

public class que5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		double length, area;
		
		System.out.print("Enter length of side: ");
		length = scanner.nextDouble();
		
		area = length*length;
		System.out.println("Area is: " + area);
		
		scanner.close();
	}
}
