package Day1;
import java.util.Scanner;

public class que6 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double cel, fahr;
		
		System.out.print("Enter the temperature in Celsius: ");
		cel = scanner.nextDouble();
		
		fahr = cel * 9/5 + 32;
		System.out.print("Temperature in Fahrenheit: " + fahr);
		
		scanner.close();
	}
}
