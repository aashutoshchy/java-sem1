package Day1;
import java.util.Scanner;

public class que13 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double total, price;
		int quantity;
		
		System.out.print("Enter price: ");
		price = scanner.nextDouble();
		
		System.out.print("Enter Quantity: ");
		quantity = scanner.nextInt();
		
		total = price*quantity;
		System.out.printf("Total Amount: %.2f", total);
		
		scanner.close();
	}
}
