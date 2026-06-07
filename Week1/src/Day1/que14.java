package Day1;
import java.util.Scanner;

public class que14 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double usDol, excRate, newAmt;
		
		System.out.print("Enter the amount in US: ");
		usDol = scanner.nextDouble();
		

		System.out.print("Enter Exchange Rate: ");
		excRate = scanner.nextDouble();
		
		newAmt = usDol * excRate;
		System.out.printf("New Amount is: %.2f", newAmt);
		
		scanner.close();
	}
}
