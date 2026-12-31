import java.util.Scanner;

import static java.lang.System.in;

public class absuletnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(in);

        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        if (n < 0) {
            n = n * (-1);
        }

        System.out.print("The absolute number is " + n);
        sc.close();

    }
}
