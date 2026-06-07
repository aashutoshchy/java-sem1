package Tutorials;

class addition {
	public static int add(int num1, int num2) {
		return num1+num2;
	}
	
	public static double add(double num1, double num2) {
		return num1+num2;
	}
	
	public static int add(int num1, int num2, int num3) {
		return num1+num2+num3;
	}
}

public class Task4 {
	public static void main(String[] Args) {
		System.out.println(addition.add(1,2));
		System.out.println(addition.add(1.1,2.3));
		System.out.println(addition.add(1,2,3));
	}
}
