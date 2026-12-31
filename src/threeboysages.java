import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.setOut;

public class threeboysages {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ram ages: ");
        int ram = sc.nextInt();
        System.out.println("Enter shyam age: ");
        int shyam= sc.nextInt();
        System.out.println("Enter Ajay age: ");
        int Ajay= sc.nextInt();
        if(ram<shyam) {
            if (ram < Ajay) {
                System.out.println("ram is a younger boy");
            } else {
                System.out.println("Ajay is a younger boy");

            }
        }else {
            if (shyam<Ajay){
                System.out.println("shyam is a younger boy");

            }else {
                System.out.println(" Ajay is a younger boy");
            }

        }

     }
}
