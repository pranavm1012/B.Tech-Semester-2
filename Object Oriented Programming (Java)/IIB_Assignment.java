import java.util.Scanner;

public class IIB_Assignment {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);

        // Input student details
        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Roll Number(AV.SC.U4CSE26XXX): ");
        int roll = sc.nextInt();

        // Input marks of 3 subjects (out of 100)
        System.out.print("Enter Math Marks (out of 100): ");
        double math = sc.nextDouble();
        System.out.print("Enter Physics Marks (out of 100): ");
        double phy = sc.nextDouble();
        System.out.print("Enter Computer Marks (out of 100): ");
        double comp = sc.nextDouble();

        // Calculating total marks and percent
        double total = math + phy + comp;
        double percentage = (total / 300) * 100 ;

        // Determining Pass/Fail
        boolean status;
        if (math >= 35 && phy >= 35 && comp >= 35){
            status = true;
        }
        else {
            status = false;
        }

        // Displaying the formatted report card
        System.out.println("-----------------------------------");
        System.out.println("Author: Pranav M ; AV.SC.U4CSE26150");
        System.out.println("===================================");
        System.out.println("STUDENT REPORT CARD");
        System.out.println("===================================");
        System.out.println("Name: " + name);
        System.out.printf("Roll No.: AV.SC.U4CSE26%03d%n", roll);
        System.out.println("-------------------------------");
        System.out.println("---Marks Of Each Subject---");
        System.out.println("Math: " + math + "/100");
        System.out.println("Physics: " + phy + "/100");
        System.out.println("Computer: " + comp + "/100");
        System.out.println("-------------------------------");
        System.out.println("---Final Summary---");
        System.out.println("Total Marks: " + total + "/300");
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Pass Status: " + status);
        if (status==true){
            System.out.println("Result: Passed.");
        }
        else {
            System.out.println("Result: Failed.");
        }
        System.out.println("===================================");

        // Closing the scanner
        sc.close();
    }
}