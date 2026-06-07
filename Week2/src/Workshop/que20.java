package Workshop;
import java.util.Scanner;

public class que20 {
    public static void main(String[] args) {

        java.util.Scanner scanner = new Scanner(System.in);

        int arr[] = { 4, 2, 11, 21, 67, 54, 97, 37, 53 };
        int num;

        System.out.print("Enter any number to check: ");
        num = scanner.nextInt();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                System.out.printf("Index of %d is %d", num, i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found.");
        }

        scanner.close();
    }
}
