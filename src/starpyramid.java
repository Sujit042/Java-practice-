import java.util.Scanner;

public class starpyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {//j varible work into i loop
            for (int j = 1; j <= n - i; j++) {//space printing
                System.out.print("  ");
            }

            for (int j = 1; j <= 2 * i - 1; j++) {//star print depant mathod
                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }
}