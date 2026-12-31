import java.awt.*;
import javax.swing.*;

public class bycycle {
    static int x = 0;          // cycle er position
    static double angle = 0;   // chaka ghurar angle

    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(600, 600);
        f.setTitle("bycycle");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setStroke(new BasicStroke(4));

                // pura cycle ta x diye soranor jonno
                g2.translate(x, 0);

                // chaka
                g2.setColor(Color.BLACK);
                g2.drawOval(70, 320, 160, 160);
                g2.drawOval(370, 320, 160, 160);

                // chakar spoke (ghurbe)
                drawSpokes(g2, 150, 400, 80);
                drawSpokes(g2, 450, 400, 80);

                // frame
                g2.setColor(Color.RED);
                g2.drawLine(150, 400, 270, 400);
                g2.drawLine(150, 400, 240, 290);
                g2.drawLine(270, 400, 240, 290);
                g2.drawLine(240, 290, 400, 290);
                g2.drawLine(270, 400, 400, 290);
                g2.drawLine(400, 290, 450, 400);

                // seat
                g2.setColor(Color.BLACK);
                g2.drawLine(220, 280, 260, 280);
                g2.drawLine(240, 280, 240, 290);

                // handle
                g2.drawLine(400, 290, 390, 260);
                g2.drawLine(390, 260, 425, 255);

                // pedal
                g2.drawOval(260, 390, 20, 20);
                g2.drawLine(270, 400, 290, 435);
            }
        };

        f.add(canvas);
        f.setVisible(true);

        // Timer: proti 20 millisecond e cycle ektu egobe
        Timer timer = new Timer(20, e -> {
            x += 2;                    // speed
            angle += 0.13;             // chaka ghurar speed
            if (x > 600) x = -550;     // dan dike berie gele bam dik theke abar ashbe
            canvas.repaint();
        });
        timer.start();
    }

    // chakar spoke aka (angle diye ghurbe)
    static void drawSpokes(Graphics2D g2, int cx, int cy, int r) {
        g2.setStroke(new BasicStroke(2));
        g2.setColor(Color.GRAY);
        for (int i = 0; i < 4; i++) {
            double a = angle + i * Math.PI / 4;
            int dx = (int) (r * Math.cos(a));
            int dy = (int) (r * Math.sin(a));
            g2.drawLine(cx - dx, cy - dy, cx + dx, cy + dy);
        }
        g2.setStroke(new BasicStroke(4));
    }
}