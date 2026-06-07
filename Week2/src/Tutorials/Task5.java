package Tutorials;

import java.util.Scanner;

public class Task5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int num1, num2;
		int isTrue = 0;
		
		System.out.print("Enter first number: ");
		num1 = scanner.nextInt();
		
		System.out.print("Enter second number: ");
		num2 = scanner.nextInt();
		
		if (num1 > num2) {
			isTrue = 1;
		} else {
			isTrue = 2;
		}
		
		switch (isTrue) {
			case 1:
				System.out.printf("%d is greater than %d", num1, num2);
				break;
			case 2:
				System.out.printf("%d is greater than %d", num2, num1);
				break;
		}
		scanner.close();
	}
}
