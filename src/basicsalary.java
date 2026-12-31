
import java.util.Scanner;
public class basicsalary {
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("enter basic salary:");
       float basic=sc.nextFloat();
       System.out.print("enter normal rate:");
       float rate=sc.nextFloat();
       float increment,new_salary;
       increment=basic*(rate/100);
       new_salary=basic+increment;
       System.out.println("new salary is :"+new_salary);
    }
}
