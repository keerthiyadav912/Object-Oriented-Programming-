import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {
        System.out.println("Palla. Sri Sai Keerthi");
        System.out.println("AV.SC.CSEU426147");
        System.out.println("CSE-B");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter restaurant name: ");
        String restaurantName = sc.nextLine();

        System.out.print("Enter total bill amount: ");
        double billAmount = sc.nextDouble();

        System.out.print("Enter tip percentage: ");
        double tipPercentage = sc.nextDouble();

        System.out.print("Enter number of people: ");
        int people = sc.nextInt();

        if (billAmount < 0 || tipPercentage < 0 || people <= 0) {
            System.out.println("Invalid input! Enter valid values.");
        } else {
            double tipAmount =
                billAmount * tipPercentage / 100;

            double totalAmount = billAmount + tipAmount;

            double amountPerPerson = totalAmount / people;

            System.out.println("\n----- RESTAURANT BILL RECEIPT -----");
            System.out.println("Restaurant Name: " + restaurantName);
            System.out.println("Bill Amount: Rs. " + billAmount);
            System.out.println("Tip Amount: Rs. " + tipAmount);
            System.out.println("Total Bill: Rs. " + totalAmount);
            System.out.println("Number of People: " + people);
            System.out.println("Each Person Owes: Rs. "
                    + String.format("%.2f", amountPerPerson));
            System.out.println("-----------------------------------");
        }

        sc.close();
    }
}
