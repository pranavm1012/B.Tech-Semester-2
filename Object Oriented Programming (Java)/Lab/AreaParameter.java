import java.util.Scanner;
class AreaParameter {
    public static void main(String args[])
    {
            System.out.println("Pranav M, AV.SC.UCSE26150");
            Scanner sc = new Scanner(System.in); {
            System.out.println("Enter Length And Breadth");
            System.out.print("Enter Length: ");
            double length = sc.nextDouble();
            System.out.print("Enter Breadth: ");
            double breadth = sc.nextDouble();
            double area = length * breadth;
            System.out.println("------------------------------------------");
            System.out.println("Dimensions of rectangle:");
            System.out.println("Area: " + area);
            double perimeter = 2*(length + breadth);
            System.out.println("Perimeter: " + perimeter);
            sc.close();
        }
    }
}
