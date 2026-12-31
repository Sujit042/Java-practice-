import java.util.Scanner;

public class leapyearnotleapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter any year: ");
        int year = sc.nextInt();

        if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
            System.out.print("this year is leap year");
        } else {
            System.out.print("this year is not leap year");
        }

        sc.close();
    }
}