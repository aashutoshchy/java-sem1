package Tutorials;

public class Task8 {
		public static void main(String[] args) {
			System.out.println("Using For Loop.");
			for(int i = 1; i<=10; i++) {
				if (i==5) {
					break;
				}
				System.out.println(i);
			}
			
			System.out.println("Using While Loop.");
			int i = 1;
			while (i<=10) {
				if (i==5) {
					break;
				}
				System.out.println(i);
				i++;
			}
		}
}
