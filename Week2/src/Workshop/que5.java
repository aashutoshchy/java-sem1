package Workshop;

import java.util.Scanner;

public class que5 {
	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        char isMedicalCause = 'N';

        System.out.print("Are you medical cause? (Y/N): ");
        isMedicalCause = scanner.next().charAt(0);

        System.out.println(isMedicalCause);

        if (isMedicalCause == 'Y') {
            System.out.println("You are not allowed to sit in the exam.");
        } else if (isMedicalCause == 'N') {
            System.out.println("You can sit in the exam.");
        } else {
            System.out.println("Enter correct value.");
        }

        scanner.close();

    }
}
