import java.util.Scanner;
public class newpatternpanting {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter n: ");
         int n = sc.nextInt();
         for (int i=1;i<=n;i++){
             for (int j=1;j<=n-i;j++){//spcae printing mathod
                 System.out.print(" "+" ");
             }
             for (int j=1;j<=n;j++){
                 System.out.print("*"+" ");//star printing mathod
             }
             System.out.println();

         }


    }
}
