import java.util.Scanner;

import static java.lang.System.in;

public class apNterms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter N terms:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.println(1 + " ");


            } else {
                System.out.println(2 * (i - 1) + " ");
            }
        }
    }
}
