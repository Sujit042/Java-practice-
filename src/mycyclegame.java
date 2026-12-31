import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class mycyclegame extends JPanel {
    static final int W = 900, H = 600;
    static double speed = 10;        // bortoman speed
    static double distance = 0;     // koto dur geche (pixel)
    static double angle = 0;        // pedal er angle
    static double wheelAngle = 0;   // chakar angle

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("City Bicycle Game");
            mycyclegame game = new mycyclegame();
            f.add(game);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setResizable(false);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);

            new Timer(20, e -> {
                distance += speed;
                wheelAngle += speed / 48.0;
                angle += speed / 96.0;
                game.repaint();
            }).start();
        });
    }

    mycyclegame() {
        setPreferredSize(new Dimension(W, H));

        // speed barano
        bindKey(KeyEvent.VK_UP, "faster", 2);
        bindKey(KeyEvent.VK_W, "faster", 2);
        bindKey(KeyEvent.VK_PAGE_UP, "faster", 2);

        // speed komano
        bindKey(KeyEvent.VK_DOWN, "slower", -1);
        bindKey(KeyEvent.VK_S, "slower", -1);
        bindKey(KeyEvent.VK_PAGE_DOWN, "slower", -1);

        // brake (sathe sathe thambe)
        bindKey(KeyEvent.VK_SPACE, "brake", -20);
    }

    // keyboard control (speed 0 theke 20)
    void bindKey(int key, String name, int change) {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key, 0), name);
        getActionMap().put(name, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                speed = Math.max(0, Math.min(20, speed + change));
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // akash ar surjo
        g2.setPaint(new GradientPaint(0, 0, new Color(110, 180, 240),
                0, 450, new Color(255, 225, 190)));
        g2.fillRect(0, 0, W, H);
        g2.setColor(new Color(255, 215, 80));
        g2.fillOval(760, 50, 70, 70);

        // city: durer building aste, kacher building taratari sore
        drawBuildings(g2, 0.2, 110, 180, 180, new Color(150, 160, 190));
        drawBuildings(g2, 0.5, 150, 100, 150, new Color(80, 90, 125));

        // footpath ar rasta
        g2.setColor(new Color(185, 180, 170));
        g2.fillRect(0, 440, W, 30);
        g2.setColor(new Color(60, 60, 65));
        g2.fillRect(0, 470, W, H - 470);
        g2.setColor(Color.WHITE);
        int dash = (int) (distance % 100);
        for (int i = -dash; i < W; i += 100) g2.fillRect(i, 535, 50, 6);

        drawLamps(g2);

        // cycle + manush (choto kore rastar upor)
        Graphics2D bike = (Graphics2D) g2.create();
        bike.translate(120, 505 - 480 * 0.6);
        bike.scale(0.6, 0.6);
        drawBicycle(bike);
        bike.dispose();

        // score board
        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRoundRect(15, 15, 360, 90, 15, 15);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 18));
        g2.drawString("Speed: " + (int) speed + " / 20", 30, 42);
        g2.drawString("Distance: " + (int) (distance / 50) + " m", 30, 67);
        g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g2.drawString("Up/W = barbe, Down/S = kombe, Space = brake", 30, 92);
        g2.dispose();
    }

    static void drawBuildings(Graphics2D g2, double factor, int width,
                              int minH, int range, Color color) {
        double offset = distance * factor;
        long first = (long) (offset / width);
        for (long i = first; i <= first + W / width + 1; i++) {
            int x = (int) (i * width - offset);
            int h = minH + (int) ((i * 73 + 31) % range);
            int y = 440 - h;
            g2.setColor(color);
            g2.fillRect(x, y, width - 12, h);
            // janala
            g2.setColor(new Color(255, 235, 150));
            for (int wy = y + 15; wy < 420; wy += 30)
                for (int wx = x + 12; wx < x + width - 32; wx += 28)
                    g2.fillRect(wx, wy, 12, 16);
        }
    }

    static void drawLamps(Graphics2D g2) {
        int shift = (int) (distance % 300);
        g2.setStroke(new BasicStroke(6));
        for (int x = -shift; x < W + 300; x += 300) {
            g2.setColor(new Color(45, 45, 50));
            g2.drawLine(x, 460, x, 290);
            g2.drawLine(x, 290, x + 30, 290);
            g2.setColor(Color.YELLOW);
            g2.fillOval(x + 22, 290, 18, 14);
        }
    }

    static void drawBicycle(Graphics2D g2) {
        // chaka
        g2.setStroke(new BasicStroke(8));
        g2.setColor(Color.BLACK);
        g2.drawOval(70, 320, 160, 160);
        g2.drawOval(370, 320, 160, 160);
        drawSpokes(g2, 150, 400, 80);
        drawSpokes(g2, 450, 400, 80);

        // frame
        g2.setStroke(new BasicStroke(7));
        g2.setColor(Color.RED);
        g2.drawLine(150, 400, 270, 400);
        g2.drawLine(150, 400, 240, 290);
        g2.drawLine(270, 400, 240, 290);
        g2.drawLine(240, 290, 400, 290);
        g2.drawLine(270, 400, 400, 290);
        g2.drawLine(400, 290, 450, 400);

        // seat ar handle
        g2.setColor(Color.BLACK);
        g2.drawLine(220, 280, 260, 280);
        g2.drawLine(240, 280, 240, 290);
        g2.drawLine(400, 290, 390, 260);
        g2.drawLine(390, 260, 425, 255);

        // pedal
        int p1x = 270 + (int) (25 * Math.cos(angle));
        int p1y = 400 + (int) (25 * Math.sin(angle));
        int p2x = 540 - p1x, p2y = 800 - p1y;
        g2.setStroke(new BasicStroke(4));
        g2.setColor(Color.DARK_GRAY);
        g2.drawLine(p1x, p1y, p2x, p2y);
        g2.fillOval(p1x - 6, p1y - 6, 12, 12);
        g2.fillOval(p2x - 6, p2y - 6, 12, 12);

        drawRider(g2, p1x, p1y, p2x, p2y);
    }

    // manush aka
    static void drawRider(Graphics2D g2, int p1x, int p1y, int p2x, int p2y) {
        int hipX = 235, hipY = 270;
        int shoulderX = 330, shoulderY = 195;

        g2.setStroke(new BasicStroke(10, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(new Color(20, 45, 130));
        drawLeg(g2, hipX, hipY, p2x, p2y);
        g2.setColor(new Color(30, 60, 160));
        drawLeg(g2, hipX, hipY, p1x, p1y);

        // dhor
        g2.setStroke(new BasicStroke(18, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(new Color(220, 60, 60));
        g2.drawLine(hipX, hipY, shoulderX, shoulderY);

        // hat, matha, helmet
        g2.setStroke(new BasicStroke(8, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(new Color(240, 190, 150));
        g2.drawLine(shoulderX, shoulderY, 425, 255);
        g2.fillOval(shoulderX + 5, shoulderY - 45, 38, 38);
        g2.setColor(Color.ORANGE);
        g2.fillArc(shoulderX + 3, shoulderY - 48, 42, 40, 0, 180);
    }

    // pa er hnatu hishab kore aka
    static void drawLeg(Graphics2D g2, int hx, int hy, int fx, int fy) {
        double thigh = 70, shin = 70;
        double dx = fx - hx, dy = fy - hy;
        double d = Math.min(Math.sqrt(dx * dx + dy * dy), thigh + shin - 1);
        double a = d / 2;
        double h = Math.sqrt(Math.max(0, thigh * thigh - a * a));
        double mx = hx + a * dx / d;
        double my = hy + a * dy / d;

        // hnatu samner dike
        int kx = (int) (mx + h * dy / d);
        int ky = (int) (my - h * dx / d);
        g2.drawLine(hx, hy, kx, ky);
        g2.drawLine(kx, ky, fx, fy);
    }

    static void drawSpokes(Graphics2D g2, int cx, int cy, int r) {
        g2.setStroke(new BasicStroke(3));
        g2.setColor(Color.GRAY);
        for (int i = 0; i < 4; i++) {
            double a = wheelAngle + i * Math.PI / 4;
            int dx = (int) (r * Math.cos(a));
            int dy = (int) (r * Math.sin(a));
            g2.drawLine(cx - dx, cy - dy, cx + dx, cy + dy);
        }
    }

    public void update() {
        
    }
}