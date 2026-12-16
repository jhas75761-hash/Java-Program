import java.util.Scanner;
public class AcademySalaryProcessor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double totalPayout = 0;

        for (int i = 1; i <= 3; i++) {

            System.out.println("\n===== Trainer " + i + " =====");

            System.out.print("Enter trainer name: ");
            String name = sc.nextLine();

            // Validate base salary
            double baseSalary;

            do {
                System.out.print("Enter base salary: ");
                baseSalary = sc.nextDouble();

                if (baseSalary <= 0) {
                    System.out.println("Error: Salary must be greater than zero.");
                }

            } while (baseSalary <= 0);

            // Validate working days
            int workingDays;

            do {
                System.out.print("Enter working days (1-31): ");
                workingDays = sc.nextInt();

                if (workingDays < 1 || workingDays > 31) {
                    System.out.println("Error: Working days must be between 1 and 31.");
                }

            } while (workingDays < 1 || workingDays > 31);

            int presentDays, paidLeave;

            // Validate attendance and paid leave
            while (true) {

                System.out.print("Enter present days: ");
                presentDays = sc.nextInt();

                System.out.print("Enter approved paid leave days: ");
                paidLeave = sc.nextInt();

                if (presentDays < 0 || paidLeave < 0) {
                    System.out.println("Error: Days cannot be negative.");
                }
                else if (presentDays + paidLeave > workingDays) {
                    System.out.println("Error: Total days cannot exceed working days.");
                }
                else {
                    break;
                }
            }

            sc.nextLine();

            // Calculate payable days
            int payableDays = presentDays + paidLeave;

            // Calculate daily rate
            double dailyRate = baseSalary / workingDays;

            // Calculate attendance percentage
            double attendance = (payableDays * 100.0) / workingDays;

            // Calculate gross payable
            double grossPayable = dailyRate * payableDays;

            // Calculate attendance penalty
            double penalty = 0;

            if (payableDays < 0.75 * workingDays) {
                penalty = baseSalary * 0.02;
            }

            // Calculate final payable
            double finalPayable = Math.max(0, grossPayable - penalty);

            // Display trainer salary details
            System.out.println("\n----- Salary Details -----");

            System.out.println("Trainer Name: " + name);
            System.out.printf("Daily Rate: %.2f%n", dailyRate);
            System.out.println("Payable Days: " + payableDays);
            System.out.printf("Attendance: %.2f%%%n", attendance);
            System.out.printf("Gross Payable: %.2f%n", grossPayable);
            System.out.printf("Penalty: %.2f%n", penalty);
            System.out.printf("Final Payable: %.2f%n", finalPayable);

            // Add to total payout
            totalPayout += finalPayable;
        }

        // Display total payout
        System.out.println("\n==============================");
        System.out.printf("TOTAL ACADEMY PAYOUT: %.2f%n", totalPayout);
        System.out.println("==============================");

        sc.close();
    }
}
    

