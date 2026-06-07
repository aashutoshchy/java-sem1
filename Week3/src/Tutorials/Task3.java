package Tutorials;

class fact{
	public static void factorial(int n) {
		int fa = 1;
		for (int i = 1; i<= n; i++) {
			fa *= i;
		}
		System.out.print("Factorial is: " + fa);
	}
}

public class Task3 {
	public static void main(String[] Args) {
		fact.factorial(5);
	}
}
