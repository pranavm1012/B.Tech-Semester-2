import java.util.Scanner;

public class IIA_Assignment {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);

        // Input dinner details
        System.out.print("Enter Restaurant Name: ");
        String restaurant = sc.nextLine();

        System.out.print("Enter Total Bill Amount: ");
        double bill = sc.nextDouble();
        System.out.print("Enter Tip Percentage (%): ");
        double tipPercent = sc.nextDouble();
        System.out.print("Enter Number of People: ");
        int people = sc.nextInt();

        // Calculating tip, grand total, and share per person
        double tipAmount = bill * (tipPercent / 100);
        double grandTotal = bill + tipAmount;
        double perPerson = grandTotal / people;

        // Displaying the formatted receipt
        System.out.println("-----------------------------------");
        System.out.println("Author: Pranav M ; AV.SC.U4CSE26150");
        System.out.println("======================================");
        System.out.println("DINNER RECEIPT");
        System.out.println("======================================");
        System.out.println("Restaurant: " + restaurant);
        System.out.println("---------------------------------");
        System.out.println("---Bill Breakdown---");
        System.out.println("Base Bill: " + bill);
        System.out.println("Tip Amount: " + tipAmount);
        System.out.println("Grand Total: " + grandTotal);
        System.out.println("---------------------------------");
        System.out.println("---Final Split---");
        System.out.println("Number of People: " + people);
        System.out.printf("Each Person Owes: %.2f\n", perPerson);
        System.out.println("======================================");

        // Closing the scanner
        sc.close();
    }
}