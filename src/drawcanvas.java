import java.awt.*;
import javax.swing.*;

public class drawcanvas {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(600, 600);
        f.setTitle("drawcanvas");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.RED);
                g.fillRect(50, 50, 200, 100);   // rectangle
                g.setColor(Color.BLUE);
                g.fillOval(350, 100, 150, 150); // circle
                g.setColor(Color.BLACK);
                g.drawLine(50, 300, 500, 400);  // line
                g.drawString("Hello Canvas!", 250, 500);
            }
        };

        f.add(canvas);
        f.setVisible(true);
    }
}