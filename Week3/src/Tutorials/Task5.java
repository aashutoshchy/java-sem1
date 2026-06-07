package Tutorials;

class Add{
	int sum;
	Add(int num1, int num2) {
		sum = num1+num2;
	}
}

public class Task5 {
	public static void main(String[] Args) {
		Add first = new Add(5, 5);
		System.out.print(first.sum);
	}
}
