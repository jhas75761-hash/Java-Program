import java.util.Scanner;
public class WorkshopRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("===== WORKSHOP REGISTRATION AND INVOICE =====");

        // Participant Name
        System.out.print("Enter Participant Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Error: Name cannot be blank.");
            return;
            
        }

        // Seat Count
        System.out.print("Enter Number of Seats (1-20): ");
        int seats = sc.nextInt();

        if (seats < 1 || seats > 20) {
            System.out.println("Error: Seats must be between 1 and 20.");
            sc.close();
            return;
        }

        // Ticket Category
        System.out.println("\nSelect Ticket Category:");
        System.out.println("1. Student (Rs. 1200)");
        System.out.println("2. Professional (Rs. 2000)");
        System.out.print("Enter Category (1 or 2): ");

        int category = sc.nextInt();

        double price;
        String categoryName;

        if (category == 1) {
            price = 1200;
            categoryName = "Student";
        } 
        else if (category == 2) {
            price = 2000;
            categoryName = "Professional";
        } 
        else {
            System.out.println("Error: Invalid category.");
            return;
        }

        // Early Bird Status
        System.out.print("Early Bird Registration? (Y/N): ");
        char earlyBird = sc.next().toUpperCase().charAt(0);

        if (earlyBird != 'Y' && earlyBird != 'N') {
            System.out.println("Error: Enter only Y or N.");
            return;
        }

        // Step 1: Calculate Subtotal
        double subtotal = price * seats;

        // Step 2: Calculate Early Bird Discount
        double earlyDiscount = 0;

        if (earlyBird == 'Y') {
            earlyDiscount = subtotal * 0.10;
        }

        // Amount after Early Bird Discount
        double amount = subtotal - earlyDiscount;

        // Step 3: Calculate Group Discount
        double groupDiscount = 0;

        if (seats >= 5) {
            groupDiscount = amount * 0.05;
        }

        // Step 4: Taxable Amount
        double taxableAmount = amount - groupDiscount;

        // Step 5: Calculate GST (18%)
        double gst = taxableAmount * 0.18;

        // Step 6: Final Amount
        double finalAmount = taxableAmount + gst;

        // Display Invoice
        System.out.println("\n========== WORKSHOP INVOICE ==========");

        System.out.println("Participant Name : " + name);
        System.out.println("Ticket Category  : " + categoryName);
        System.out.println("Number of Seats  : " + seats);

        System.out.printf("Subtotal         : Rs. %.2f%n", subtotal);
        System.out.printf("Early Discount   : Rs. %.2f%n", earlyDiscount);
        System.out.printf("Group Discount   : Rs. %.2f%n", groupDiscount);
        System.out.printf("Taxable Amount   : Rs. %.2f%n", taxableAmount);
        System.out.printf("GST (18%%)        : Rs. %.2f%n", gst);
        System.out.printf("Final Payable     : Rs. %.2f%n", finalAmount);

        System.out.println("======================================");

        sc.close();
    }
}

