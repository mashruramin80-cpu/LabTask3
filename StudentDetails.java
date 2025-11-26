import java.util.Scanner;

public class StudentDetails {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

        // Taking student data as input
        System.out.println(); // This creates a blank line first
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter student ID: ");
        int studentID = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter student age: ");
        int studentAge = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter student fee: ");
        float studentFee = Float.parseFloat(scanner.nextLine());

        System.out.print("Enter student grade: ");
        char studentGrade = scanner.nextLine().charAt(0);

        // Printing student details
        System.out.println("\nStudent Details:");
        System.out.println("Student name: " + studentName);
        System.out.println("Student ID: " + studentID);
        System.out.println("Student age: " + studentAge);
        System.out.println("Student fee: " + studentFee);
        System.out.println("Student grade: " + studentGrade);

        scanner.close();
    }
}