import javax.swing.*;
import java.util.Arrays;
import java.util.Scanner;

import static java.lang.System.*;

public class profitloss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(in);
        System.out.print("enter cost price:");
        int cp= sc.nextInt();
        System.out.println("enter selling price:");
        int sp= sc.nextInt();
        if(sp>cp){
            System.out.println("you made a profit");
            System.out.println("total profit is: "+(sp-cp));
            System.out.print("thank you visit all time ");

        }else {
            System.out.println("you incurred a loss");
            System.out.println("total loss is: "+(cp-sp));
            System.out.print("pls taka dao");

        }


    }
}
