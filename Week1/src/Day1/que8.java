package Day1;
import java.util.Scanner;

public class que8 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int p, t;
		double r;
		
		System.out.print("Enter the Principle: ");
		p = scanner.nextInt();
		
		System.out.print("Enter the time: ");
		t = scanner.nextInt();
		
		System.out.print("Enter the rate: ");
		r = scanner.nextDouble();
		
		double si = (p*t*r)/100;
		
		System.out.printf("Simple Interest: %.2f", si);
		
		scanner.close();
	}
}
