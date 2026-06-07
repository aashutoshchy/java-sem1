package Workshop;
import java.io.*;
import java.util.Scanner;

class Student {
    String firstName, lastName, address, contactNumber;
    int semester;

    Student(String firstName, String lastName, String address, String contactNumber, int semester) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.semester = semester;
    }

    public String toCSV() {
        return firstName + "," + lastName + "," + address + "," + contactNumber + "," + semester;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.print("Contact Number: ");
        String contactNumber = sc.nextLine();

        System.out.print("Semester: ");
        int semester = sc.nextInt();

        Student s = new Student(firstName, lastName, address, contactNumber, semester);

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("students.csv", true));

            bw.write(s.toCSV());
            bw.newLine();

            bw.close();

            System.out.println("Data written to CSV file.");

        } catch (IOException e) {
            e.printStackTrace();
        }

        sc.close();
    }
}