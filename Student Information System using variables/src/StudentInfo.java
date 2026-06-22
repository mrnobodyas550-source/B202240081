import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        String fullName;
        String indexNumber;
        int age;
        char gender;
        String department;
        int level;
        double gpa;
        String adultStatus;
        String academicClass;

        // Input
        System.out.print("Enter Full Name: ");
        fullName = input.nextLine();

        System.out.print("Enter Index Number: ");
        indexNumber = input.nextLine();

        System.out.print("Enter Age: ");
        age = input.nextInt();

        System.out.print("Enter Gender (M/F): ");
        gender = input.next().charAt(0);

        input.nextLine(); // clear buffer

        System.out.print("Enter Department: ");
        department = input.nextLine();

        System.out.print("Enter Level: ");
        level = input.nextInt();

        System.out.print("Enter GPA: ");
        gpa = input.nextDouble();

        // Adult status
        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }

        // GPA classification
        if (gpa >= 3.5 && gpa <= 4.0) {
            academicClass = "First Class";
        } else if (gpa >= 3.0 && gpa <= 3.49) {
            academicClass = "Second Class Upper";
        } else if (gpa >= 2.5 && gpa <= 2.99) {
            academicClass = "Second Class Lower";
        } else {
            academicClass = "Pass";
        }

        // Output
        System.out.println("\n STUDENT PROFILE ");
        System.out.println("Name: " + fullName);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
        System.out.println("===========================");

        input.close();
    }
}