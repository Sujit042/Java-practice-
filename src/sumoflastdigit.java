import java.util.Scanner;

public class sumoflastdigit {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter your choose number: ");
       int n = sc.nextInt();
       int multipal = 1;
       while (n!=0){
           int lastdigit = n%10;
           multipal*= lastdigit;
           n/=10;

       }
       System.out.println("sum are: "+multipal);

    }
}
