
import java.util.Scanner;

class Student {

    int studentId;
    String studentName;
    double marks;

    Student(int studentId, String studentName, double marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    String calculateGrade() {

        if (marks >= 80) {
            return "A";

        } else if (marks >= 70) {
            return "B";

        } else if (marks >= 60) {
            return "C";

        } else if (marks >= 50) {
            return "D";

        } else {
            return "F";
        }
    }

    void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("--------------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Student[] students = {

                new Student(101, "Emma", 85),
                new Student(102, "Maha", 72),
                new Student(103, "Paul", 65),
                new Student(104, "Kiza", 48),
                new Student(105, "Josh", 90)
        };

        int choice;

        do {

            System.out.println(" STUDENT RECORD MANAGEMENT SYSTEM");

            System.out.println("1. Display All Students");
            System.out.println("2. Search for a Student");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nALL STUDENT RECORDS");

                    for (int i = 0; i < students.length; i++) {

                        students[i].displayDetails();
                    }

                    break;

                case 2:

                    System.out.print("Enter Student ID to search: ");

                    int searchId = input.nextInt();

                    boolean found = false;

                    for (int i = 0; i < students.length; i++) {

                        if (students[i].studentId == searchId) {

                            System.out.println("\nSTUDENT FOUND");

                            students[i].displayDetails();

                            found = true;

                            break;
                        }
                    }

                    if (found == false) {

                        System.out.println("Student record not found.");
                    }

                    break;

                case 3:

                    System.out.println("\nThank you for using the system.");
                    System.out.println("Program terminated.");

                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 3);
        input.close();
    }
}
