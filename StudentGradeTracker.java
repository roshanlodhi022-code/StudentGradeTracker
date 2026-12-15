import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[][] marks = new int[n][3];

        // Input student details
        for (int i = 0; i < n; i++) {

            System.out.print("\nEnter student name: ");
            names[i] = sc.next();

            System.out.println("Enter marks of 3 subjects:");

            for (int j = 0; j < 3; j++) {
                marks[i][j] = sc.nextInt();
            }
        }

        // Display student report
        System.out.println("\n===== STUDENT GRADE REPORT =====");

        for (int i = 0; i < n; i++) {

            int total = 0;
            int highest = marks[i][0];
            int lowest = marks[i][0];

            for (int j = 0; j < 3; j++) {

                total += marks[i][j];

                if (marks[i][j] > highest) {
                    highest = marks[i][j];
                }

                if (marks[i][j] < lowest) {
                    lowest = marks[i][j];
                }
            }

            double average = total / 3.0;

            System.out.println("\nStudent Name: " + names[i]);
            System.out.println("Average Marks: " + average);
            System.out.println("Highest Marks: " + highest);
            System.out.println("Lowest Marks: " + lowest);
        }

        sc.close();
    }
}