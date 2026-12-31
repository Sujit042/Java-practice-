
import java.util.Scanner;

public class circulinput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of radius: ");
        double radius = sc.nextDouble();

        double pi = 3.14;
        double area = pi * radius * radius;

        System.out.println("The value of area: " + area);

        sc.close();
    }
}