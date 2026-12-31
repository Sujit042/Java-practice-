import java.awt.*;
import javax.swing.*;

public class Car {
    static int x = 0;            // car er position
    static double angle = 0;     // chaka ghurar angle
    static int roadOffset = 0;   // rastar line soranor jonno
    static boolean running = true;

    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(800, 500);
        f.setTitle("Car");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();

                // akash
                g2.setColor(new Color(135, 206, 235));
                g2.fillRect(0, 0, w, 330);

                // sun
                g2.setColor(Color.YELLOW);
                g2.fillOval(650, 40, 70, 70);

                // meghe
                drawCloud(g2, 100, 60);
                drawCloud(g2, 380, 100);

                // rasta
                g2.setColor(new Color(60, 60, 60));
                g2.fillRect(0, 330, w, 170);

                // rastar majher line (soreo jabe)
                g2.setColor(Color.WHITE);
                for (int i = -80; i < w; i += 80) {
                    g2.fillRect(i + roadOffset, 410, 40, 6);
                }

                // pura car x diye soranor jonno
                g2.translate(x, 0);
                drawCar(g2);
            }
        };

        // Space key diye start/stop toggle
        canvas.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("SPACE"), "toggle");
        canvas.getActionMap().put("toggle", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                running = !running;
            }
        });

        f.add(canvas);
        f.setVisible(true);

        Timer timer = new Timer(20, e -> {
            if (running) {
                x += 4;
                angle += 0.2;
                roadOffset -= 6;
                if (roadOffset < -80) roadOffset = 0;
                if (x > 800) x = -330;
            }
            canvas.repaint();
        });
        timer.start();
    }

    // ===== CAR =====
    static void drawCar(Graphics2D g2) {
        // car er niche er chhaya
        g2.setColor(new Color(0, 0, 0, 70));
        g2.fillOval(40, 395, 260, 20);

        // upor er cabin
        g2.setColor(new Color(200, 30, 30));
        int[] cx = {110, 140, 220, 260};
        int[] cy = {300, 245, 245, 300};
        g2.fillPolygon(cx, cy, 4);

        // jangla
        g2.setColor(new Color(173, 216, 230));
        int[] wx1 = {125, 147, 175, 175};
        int[] wy1 = {298, 255, 255, 298};
        g2.fillPolygon(wx1, wy1, 4);
        int[] wx2 = {185, 185, 215, 245};
        int[] wy2 = {298, 255, 255, 298};
        g2.fillPolygon(wx2, wy2, 4);

        // niche er boro body
        g2.setColor(new Color(220, 40, 40));
        g2.fillRoundRect(40, 295, 260, 70, 30, 30);

        // dorjar line
        g2.setColor(new Color(140, 20, 20));
        g2.setStroke(new BasicStroke(2));
        g2.drawLine(180, 298, 180, 360);

        // dorjar handle
        g2.setColor(Color.DARK_GRAY);
        g2.fillRoundRect(190, 312, 18, 5, 4, 4);

        // samner headlight
        g2.setColor(Color.YELLOW);
        g2.fillOval(282, 310, 18, 18);
        // headlight er alo
        g2.setColor(new Color(255, 255, 150, 90));
        int[] lx = {298, 380, 380};
        int[] ly = {315, 295, 345};
        g2.fillPolygon(lx, ly, 3);

        // pechoner light
        g2.setColor(new Color(255, 0, 0));
        g2.fillRoundRect(40, 315, 10, 18, 4, 4);

        // bumper
        g2.setColor(Color.DARK_GRAY);
        g2.fillRoundRect(35, 350, 270, 12, 8, 8);

        // chaka
        drawWheel(g2, 100, 365, 32);
        drawWheel(g2, 245, 365, 32);
    }

    // chaka (ghurbe)
    static void drawWheel(Graphics2D g2, int cx, int cy, int r) {
        // tyre
        g2.setColor(Color.BLACK);
        g2.fillOval(cx - r, cy - r, 2 * r, 2 * r);
        // rim
        g2.setColor(Color.LIGHT_GRAY);
        g2.fillOval(cx - r + 8, cy - r + 8, 2 * (r - 8), 2 * (r - 8));

        // spoke
        g2.setStroke(new BasicStroke(3));
        g2.setColor(Color.DARK_GRAY);
        for (int i = 0; i < 5; i++) {
            double a = angle + i * 2 * Math.PI / 5;
            int dx = (int) ((r - 9) * Math.cos(a));
            int dy = (int) ((r - 9) * Math.sin(a));
            g2.drawLine(cx, cy, cx + dx, cy + dy);
        }
        // majher hub
        g2.setColor(Color.DARK_GRAY);
        g2.fillOval(cx - 5, cy - 5, 10, 10);
    }

    static void drawCloud(Graphics2D g2, int x, int y) {
        g2.setColor(Color.WHITE);
        g2.fillOval(x, y, 60, 30);
        g2.fillOval(x + 25, y - 12, 55, 38);
        g2.fillOval(x + 55, y, 60, 30);
    }
}