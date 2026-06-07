package Tutorials;

public class Task9 {
	public static void main(String[] args) {
		System.out.println("Using For Loop.");
		int i = 1;
		for(i = 1; i<=10; i++) {
			if (i==5) {
				continue;
			}
			System.out.println(i);
		}
		
		System.out.println("Using While Loop.");
		
		while (i<=10) {
			if (i==5) {
				continue;
			}
			System.out.println(i);
			i++;
		}
	}
}
