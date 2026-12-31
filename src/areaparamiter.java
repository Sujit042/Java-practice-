import java.util.Scanner;

import static java.lang.System.in;

public class areaparamiter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(in);
        System.out.println("enter length:");
        int length= sc.nextInt();
        System.out.println("enter breadth:");
        int breadth= sc.nextInt();
        int area=length*breadth;
        int paramiter=2*(length+breadth);
        if(area>paramiter){
            System.out.println("area is geter then paramiter");
        }else {
            System.out.println("paramiter is geter then area");
        }

    }
}
