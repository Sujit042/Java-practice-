import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class primecompositeNO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Eenter N number: ");
        int n = sc.nextInt();
        boolean flag = false;//false means prime;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                flag = true;
                break;
            }
        }
        if (n==1){
            System.out.println("nathier composite and prime");
        }

       else if(flag==false){
            System.out.println("prime");
        }else {
            System.out.println("composite");
        }


    }
}
