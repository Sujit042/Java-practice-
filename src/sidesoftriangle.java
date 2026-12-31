import java.util.Scanner;
import javax.swing.*;
import java.awt.*;

public class sidesoftriangle {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a first sides: ");
        int a = sc.nextInt();

        System.out.println("Enter a second sides: ");
        int b = sc.nextInt();

        System.out.println("Enter third sides: ");
        int c = sc.nextInt();

        if (a+b>c && b+c>a && a+c>b) {
            System.out.println("valid triangle");

            JFrame f = new JFrame("Triangle Drawing");

            f.setSize(500, 500);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel p = new JPanel() {
                public void paintComponent(Graphics g) {
                    super.paintComponent(g);

                    int x[] = {100, 300, 200};
                    int y[] = {300, 300, 100};

                    g.setColor(Color.BLUE);
                    g.fillPolygon(x, y, 3);
                }
            };

            f.add(p);//add panel with triangle
            f.setVisible(true);//window screen visible

        } else {
            System.out.println("invalid triangle");
        }

        sc.close();
    }
}