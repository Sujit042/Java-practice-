
import java.util.Scanner;
public class sumofinput {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("enter of fast value: ");
        int a1= sc.nextInt();
        System.out.print("enter of secound number: ");
        int a2=sc.nextInt();
        int sum=a1+a2;
        System.out.println("total is: "+sum);

    //reminder calculate
        System.out.print("enter fast number: ");
        int a= sc.nextInt();
        System.out.print("enter secound number: ");
        int b= sc.nextInt();
        System.out.print("Enter operator (+, -, *, /, %): ");
        char op = sc.next().charAt(0);

        //formula start
        if (op == '%') {
            System.out.println("Remainder = " + (a % b));
        }
        else if (op == '*') {
            System.out.println("Multiplication = " + (a * b));
        }
        else if (op == '/') {
            if (b != 0)
                System.out.println("Division = " + (a / b));
            else
                System.out.println("Cannot divide by zero!");
        }
        else if (op == '+') {
            System.out.println("Addition = " + (a + b));
        }
        else if (op == '-') {
            System.out.println("Subtraction = " + (a - b));
        }
        else {
            System.out.println("Invalid operator!");
        }

    }

}