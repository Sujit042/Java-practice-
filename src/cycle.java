import java.util.Scanner;
import javax.swing.*;
import java.awt.*;

import static java.lang.System.in;

public class cycle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st side:");
        int a= sc.nextInt();
        System.out.println("Enter 2nd side:");
        int b= sc.nextInt();
        System.out.println("Enter 3rd side:");
        int c= sc.nextInt();
        System.out.println("Enter 4th side:");
        int d= sc.nextInt();

        if (a == b && b == c && c == d)
        {
            System.out.println("Square");
            JFrame f= new JFrame( " cycle");

            f.setSize(500, 500);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel p =  new JPanel(){
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);

                    int x[] ={100,300,200,150};
                    int y[] ={200,100,300,150};
                    g.setColor(Color.BLUE);
                    g.fillPolygon(x, y, 4);
                }
            };
            f.add(p);//add panel with triangle
            f.setVisible(true);//window screen visible


        }else {
            System.out.println("invalid cycle");

        }

        sc.close();
    }
}
