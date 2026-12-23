import java.util.Scanner;
class StudentDetails{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name:");
        String name = sc.next();
        
        System.out.print("Enter Student Roll No.(AV.SC.U4CSE261XX):");
        int roll = sc.nextInt();
 
        System.out.print("Enter Student's CGPA:");
        double cgpa = sc.nextDouble();

        System.out.print("Enter Student's Attendance:");
        float attendance = sc.nextFloat();

        sc.close();

        System.out.println("----------------------------------------------");
        System.out.println("-----STUDENT SUMMARY-----");
        System.out.println("Name: " + name);
        System.out.println("Roll No.:AV.SC.U4CSE261"+roll);
        System.out.println("Attendance: " + attendance);
        System.out.println("CGPA: " + cgpa);
        if (cgpa>=7 && attendance>=75) {
            System.out.println("PASS STATUS= " + true);
        } else {
            System.out.println("PASS STATUS= " + false);
        }
        System.out.println("----------------------------------------------");
        }
    }
