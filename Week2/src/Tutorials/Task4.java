package Tutorials;

import java.util.Scanner;

public class Task4 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		double num1, num2, result= 0;
		char op;
		boolean validOp = true;
		
		System.out.print("Enter first number: ");
		num1 = scanner.nextInt();
		
		System.out.print("Enter operator: ");
		op = scanner.next().charAt(0);
		
		System.out.print("Enter second number: ");
		num2 = scanner.nextInt();
		
		switch(op) {
			case '+':
				result = num1+num2;
				break;
			case '-':
				result = num1-num2;
				break;
			case '*':
				result = num1*num2;
				break;
			case '/':
				if (num2 <= 0) {
					System.out.print("Cannot divide by 0");
					validOp = false;
				} else {
					result = num1/num2;
				}
				break;
			default:
				System.out.print("Something went wrong!!!");
				validOp = false;
				
		}
		
		if (validOp) {
			System.out.printf("%.2f %c %.2f = %.2f", num1, op, num2, result);
		}
		
		scanner.close();
	}
}
