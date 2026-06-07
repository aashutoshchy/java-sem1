package Day1;
import java.util.Scanner;

public class que10 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double length, width, area;
		
		System.out.print("Enter Length of rectangle: ");
		length = scanner.nextDouble();
		
		System.out.print("Enter Width of rectangle: ");
		width = scanner.nextDouble();
		
		area = length * width;
		System.out.println("Area of rectangle: " + area);
		
		scanner.close();
	}
}
