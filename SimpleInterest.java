import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the principal amount:");
        double principal = Myobj.nextDouble();
        System.out.println("Enter rate of interest:");
        double rate = Myobj.nextDouble();
        System.out.println("Enter time in years:");
        double time = Myobj.nextDouble();
        double interest = (principal * rate * time) / 100;
        System.out.println("Simple interest is: " + interest);
        Myobj.close();
    }

}
