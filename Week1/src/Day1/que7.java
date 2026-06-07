package Day1;
import java.util.Scanner;

public class que7 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double radius, height, volume;
		
		System.out.print("Enter radius of cylinder: ");
		radius = scanner.nextDouble();
		
		System.out.print("Enter height of cylinder: ");
		height = scanner.nextDouble();
		
		volume = Math.PI * Math.pow(radius, 2) * height;
		
		System.out.printf("Volume of Cylinder: %.2f", volume);
		
		scanner.close();
	}
}
