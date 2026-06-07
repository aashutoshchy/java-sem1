package Day1;
import java.util.Scanner;

public class que15 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int num1, num2, sum, diff, prod, div;
		
		System.out.print("Enter first number: ");
		num1 = scanner.nextInt();
		
		System.out.print("Enter second number: ");
		num2 = scanner.nextInt();
		
		sum = num1 + num2;
		System.out.println("Sum: " + sum);
		
		diff = num1 - num2;
		System.out.println("Difference: " + diff);
		
		prod = num1 * num2;
		System.out.println("Product: " + prod);
		
		div = num1 / num2;
		System.out.println("Division: " + div);
		
		scanner.close();
	}
}
