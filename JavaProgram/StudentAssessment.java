import java.util.Scanner;
public class StudentAssessment {
    // Calculate total marks
    static int calculateTotal(int[] marks) {
        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }

        return total;
    }

    // Calculate average
    static double calculateAverage(int total) {
        return total / 5.0;
    }

    // Check pass or fail
    static boolean checkPass(int[] marks) {

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] < 35) {
                return false;
            }
        }

        return true;
    }

    // Calculate grade
    static String calculateGrade(double average, boolean passed) {

        if (!passed) {
            return "F";
        }
        else if (average >= 85) {
            return "A";
        }
        else if (average >= 70) {
            return "B";
        }
        else if (average >= 55) {
            return "C";
        }
        else {
            return "D";
        }
    }

    // Find highest scoring subject
    static String highestSubject(int[] marks, String[] subjects) {

        int highest = 0;

        for (int i = 1; i < marks.length; i++) {

            if (marks[i] > marks[highest]) {
                highest = i;
            }
        }

        return subjects[highest];
    }

    // Find lowest scoring subject
    static String lowestSubject(int[] marks, String[] subjects) {

        int lowest = 0;

        for (int i = 1; i < marks.length; i++) {

            if (marks[i] < marks[lowest]) {
                lowest = i;
            }
        }

        return subjects[lowest];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] subjects = {
            "Java",
            "Database",
            "Web Technology",
            "Computer Networks",
            "Software Testing"
        };

        double classTotal = 0;

        // Process 10 students
        for (int s = 1; s <= 10; s++) {

            System.out.println("\n===== Student " + s + " =====");

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int[] marks = new int[5];

            // Take and validate marks
            for (int i = 0; i < 5; i++) {

                while (true) {

                    System.out.print("Enter marks for "
                            + subjects[i] + ": ");

                    marks[i] = sc.nextInt();

                    if (marks[i] >= 0 && marks[i] <= 100) {
                        break;
                    }
                    else {
                        System.out.println(
                            "Invalid marks! Enter between 0 and 100."
                        );
                    }
                }
            }

            sc.nextLine();

            // Call methods
            int total = calculateTotal(marks);

            double average = calculateAverage(total);

            boolean passed = checkPass(marks);

            String grade = calculateGrade(average, passed);

            String highest = highestSubject(marks, subjects);

            String lowest = lowestSubject(marks, subjects);

            // Display result
            System.out.println("\n===== RESULT =====");

            System.out.println("Student Name: " + name);

            System.out.println("Total Marks: " + total);

            System.out.printf("Average: %.2f%n", average);

            System.out.println("Status: "
                    + (passed ? "PASS" : "FAIL"));

            System.out.println("Grade: " + grade);

            System.out.println("Highest Subject: " + highest);

            System.out.println("Lowest Subject: " + lowest);

            // Add average to class total
            classTotal = classTotal + average;
        }

        // Calculate class average
        double classAverage = classTotal / 10;

        System.out.println("\n========================");

        System.out.printf("CLASS AVERAGE: %.2f%n", classAverage);

        System.out.println("========================");

        sc.close();
    }
}
    

