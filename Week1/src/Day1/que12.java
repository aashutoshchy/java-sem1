package Day1;
import java.util.Scanner;

public class que12 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double radius, area;
		
		System.out.print("Enter the radius of circle: ");
		radius = scanner.nextDouble();
		

		area = Math.PI * radius * radius;
		System.out.printf("Area of Circle: %.2f", area);
		
		scanner.close();
	}
}
