package Workshop;



import java.util.Scanner;

public class arrayeg {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] marks = new int[5];
        int sum = 0, average = 0;

        System.out.println("Enter values: ");;

        for (int i = 0; i < 5; i++) {
            marks[i] = scanner.nextInt();
        }
        
        System.out.print("Sum is: ");
        
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        
        System.out.print(sum);

        System.out.printf("\nAverage is: %d", sum/marks.length);

        scanner.close();
    }
}
