
import java.util.Scanner;
public class calculatercreat {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.print("enter 1st number: ");
         double a=sc.nextDouble();
         System.out.print("enter 2nd number: ");
        double b=sc.nextDouble();
         System.out.println("enter opreter(+,-,*,%,/): ");
         char op = sc.next().charAt(0);
         if(op=='%'){
             System.out.println("reminder is: "+(a%b));

         }
         else if(op=='+'){
             System.out.println("addtision is: "+(a+b));
         }
         else if (op=='/'){
             if(b!=0)
             System.out.println("division is: "+(a/b));
             else
                 System.out.println("cannot divide by zero!");
         } else if (op=='*')
         {
             System.out.println("Multiplication is: "+(a*b));
         }
         else if (op=='-')
         {
         System.out.println("substrction is: "+(a-b));}




     }
}
