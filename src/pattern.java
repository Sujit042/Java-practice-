import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of rows: ");
        int m = sc.nextInt();
//        System.out.println("Enter no of coloms: ");
//       int n = sc.nextInt();
        for (int i=1;i<=m;i++){
            for (int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }


    }
}
