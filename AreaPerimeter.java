import java.util.Scanner;

class AreaPerimeter {
    public static void main(String args[]) {

        Scanner Myobj = new Scanner(System.in);
        System.out.println("P.Sri Sai Keerthi");
        System.out.println("AV.SC.U4CSE26147");
        System.out.println("CSE-B");
        System.out.println("Enter Length and Breadth");
        System.out.println("Enter Length: ");
        double Length = Myobj.nextDouble();

        System.out.println("Enter breadth: ");
        double Breadth = Myobj.nextDouble();

        double area = Length * Breadth;
        double perimeter = 2 * (Length + Breadth);

        System.out.println("Area of rectangle: " + area);
        System.out.println("Perimeter of the rectangle: " + perimeter);

        Myobj.close();
    }
}