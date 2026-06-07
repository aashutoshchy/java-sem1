package Tutorials;

import java.util.Scanner;

public class Task7 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int num, fact =1;
		System.out.print("Enter first number: ");
		num = scanner.nextInt();
		
		for(int i = 1; i<= num; i++) {
			fact *= i;
		}
		System.out.print(fact);
		
		scanner.close();
	}
}