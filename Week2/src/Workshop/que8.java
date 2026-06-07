package Workshop;
import java.util.Scanner;

public class que8 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double physics, chemistry, biology, math, computer;
        double percentage;
        char grade;

        System.out.print("Enter the marks in Physics: ");
        physics = scanner.nextDouble();

        System.out.print("Enter the marks in Chemistry: ");
        chemistry = scanner.nextDouble();

        System.out.print("Enter the marks in Biology: ");
        biology = scanner.nextDouble();

        System.out.print("Enter the marks in Math: ");
        math = scanner.nextDouble();

        System.out.print("Enter the marks in Computer: ");
        computer = scanner.nextDouble();

        percentage = ((physics + chemistry + biology + math + computer) / 500) * 100;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 80) {
            grade = 'B';
        } else if (percentage >= 70) {
            grade = 'C';
        } else if (percentage >= 60) {
            grade = 'D';
        } else if (percentage >= 40) {
            grade = 'E';
        } else {
            grade = 'F';
        }

        System.out.printf("Your total percentage is %.2f%%\n", percentage);
        System.out.println("Your grade is: " + grade);

        scanner.close();
    }
}
