import java.util.Scanner;

public class pyramidnumberprint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        // uper side half
        for (int i = 1; i <= n; i++) { //line & main mathode
            for (int j = 1; j <= n - i; j++) {//space print
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {//uper pyramid mathod
                System.out.print((char) (j + 64) + " ");
            }
            System.out.println();
        }

        // down side half
        for (int i = n - 1; i >= 1; i--) {//line decress
            for (int j = 1; j <= n - i; j++) {//space
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {// down mathode
                System.out.print((char) (j + 64) + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}