package Workshop;

import java.util.Scanner;

public class test {
	
	public static void main(String[] Args) {

	Scanner scanner = new Scanner(System.in);
	
	double cel = 0, fah = 0;
	
	System.out.print("Enter temperature in Celsius: ");
	cel = scanner.nextDouble();
			
	fah = (9/5*cel)+32;
	
	System.out.printf("Temperature in Fahreinheit is: %.2f", fah);
	
	scanner.close();
	}
	
}
