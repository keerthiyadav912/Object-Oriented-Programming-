import java.util.Scanner;

public class TempConverter {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the temperature in Celcius:");
        double celsius = Myobj.nextDouble();
        double farenheit = (celsius * 9 / 5) + 32;
        System.out.println("Temperature in Farenheit:" + farenheit);
        Myobj.close();
    }
}