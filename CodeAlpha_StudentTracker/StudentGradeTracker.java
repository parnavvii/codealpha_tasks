import java.util.Scanner;

public class StudentGradeTracker {

    public static String calculateGrade(int marks) {
        if (marks >= 90)
            return "A";
        else if (marks >= 80)
            return "B";
        else if (marks >= 70)
            return "C";
        else if (marks >= 60)
            return "D";
        else
            return "F";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Student Grade Tracker =====");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = -1;
        int lowest = 101;
        String topper = "";
        String lowStudent = "";

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            names[i] = sc.nextLine();

            while (true) {
                System.out.print("Enter Marks (0-100): ");
                marks[i] = sc.nextInt();

                if (marks[i] >= 0 && marks[i] <= 100)
                    break;

                System.out.println("Invalid Marks! Enter between 0 and 100.");
            }

            sc.nextLine();

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
                topper = names[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowStudent = names[i];
            }
        }

        double average = (double) total / n;

        System.out.println("\n===============================");
        System.out.println("        STUDENT REPORT");
        System.out.println("===============================");

        System.out.printf("%-15s %-10s %-10s %-10s%n",
                "Name", "Marks", "Grade", "Status");

        for (int i = 0; i < n; i++) {

            String grade = calculateGrade(marks[i]);

            String status;

            if (marks[i] >= 40)
                status = "Pass";
            else
                status = "Fail";

            System.out.printf("%-15s %-10d %-10s %-10s%n",
                    names[i], marks[i], grade, status);
        }

        System.out.println("\n===============================");
        System.out.println("Average Marks : " + average);
        System.out.println("Highest Marks : " + highest + " (" + topper + ")");
        System.out.println("Lowest Marks  : " + lowest + " (" + lowStudent + ")");
        System.out.println("===============================");

        sc.close();
    }
}