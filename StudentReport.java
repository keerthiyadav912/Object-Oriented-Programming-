import java.util.Scanner;

public class StudentReport {
    public static void main(String[] args) {
        System.out.println("Palla. Sri Sai Keerthi");
        System.out.println("AV.SC.U4CSE26147");
        System.out.println("CSE-B");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Full Name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter Mathematics marks: ");
        double maths = sc.nextDouble();

        System.out.print("Enter Physics marks: ");
        double physics = sc.nextDouble();

        System.out.print("Enter Computers marks: ");
        double computers = sc.nextDouble();

        if (maths < 0 || maths > 100 ||
            physics < 0 || physics > 100 ||
            computers < 0 || computers > 100) {

            System.out.println("Invalid marks! Enter marks between 0 and 100.");

        } else {

            double total = maths + physics + computers;

            double percentage = (total / 300) * 100;

            String status;

            if (maths >= 35 && physics >= 35 &&
                computers >= 35) {
                status = "PASS";
            } else {
                status = "FAIL";
            }

            System.out.println("\n------ STUDENT REPORT CARD ------");
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Student Name: " + fullName);
            System.out.println("Mathematics: " + maths);
            System.out.println("Physics: " + physics);
            System.out.println("Computers: " + computers);
            System.out.println("Total Marks: " + total + "/300");
            System.out.println("Percentage: "
                    + String.format("%.2f", percentage) + "%");
            System.out.println("Result: " + status);
            System.out.println("---------------------------------");
        }

        sc.close();
    }
}
