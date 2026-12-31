import java.util.Scanner;

public class largestofthreenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a fast number:");
        int a= sc.nextInt();
        System.out.println("enter a secound number:");
        int b= sc.nextInt();
        System.out.println("enter a thard number:");
        int c= sc.nextInt();
        if (a>b && a>c){
            System.out.println("A is a largest number of them: "+(a-(b-c)));
        }
        if (b>a && b>c){
            System.out.println("B is a largest number of them: "+(b-(a-c)));

        }
        if (c>a && c>b){
            System.out.println("C is the largest number of them: "+(c-(b-a)));
        }
    }
}
