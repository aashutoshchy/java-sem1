package Day1;
import java.util.Scanner;

public class que11 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double miles, km;
		
		System.out.print("Enter distance in miles: ");
		miles = scanner.nextDouble();
		

		km = miles * 1.60934;
		System.out.println("Distance in KM: " + km);
		
		scanner.close();
	}
}
