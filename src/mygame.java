import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class mygame extends JPanel {
    static final int W = 900, H = 600, ROAD = 505;
    static final int DOG = 0, CAR = 1, BIRD = 2, COIN = 3, HEART = 4;

    static class Thing {
        int type;
        double x, y;
        int w, h;
        int hp, maxHp, flash;          // enemy health
        Thing(int type, double x, double y, int w, int h) {
            this.type = type; this.x = x; this.y = y; this.w = w; this.h = h;
            maxHp = type == DOG ? 2 : type == CAR ? 3 : type == BIRD ? 1 : 0;
            hp = maxHp;
        }
        boolean enemy() { return maxHp > 0; }
        Rectangle box() { return new Rectangle((int) x, (int) y, w, h); }
    }

    static class Stone {
        double x, y, dy;
        Stone(double x, double y, double dy) { this.x = x; this.y = y; this.dy = dy; }
    }

    // floating "-20" / "KILL" text
    static class Popup {
        String text; double x, y; Color color; int life = 40;
        Popup(String text, double x, double y, Color color) {
            this.text = text; this.x = x; this.y = y; this.color = color;
        }
    }

    final java.util.List<Thing> things = new ArrayList<>();
    final java.util.List<Stone> stones = new ArrayList<>();
    final java.util.List<Popup> popups = new ArrayList<>();
    final Random random = new Random();

    double speed, distance, jump, velocity;
    int health, score, level, ammo, safeTime, spawnTime, reload, tick, best;
    int kills, hurtFlash;
    boolean started, paused, over;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("City Bicycle Game");
            mygame game = new mygame();
            f.add(game);
            f.pack();
            f.setResizable(false);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setVisible(true);
            game.requestFocusInWindow();
            new javax.swing.Timer(20, e -> { game.update(); game.repaint(); }).start();
        });
    }

    mygame() {
        setPreferredSize(new Dimension(W, H));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) { press(e.getKeyCode()); }
        });
        reset();
    }

    void reset() {
        things.clear();
        stones.clear();
        popups.clear();
        speed = 10; distance = 0; jump = 0; velocity = 0;
        health = 100; score = 0; level = 1; ammo = 15;
        safeTime = 0; spawnTime = 60; reload = 0; tick = 0;
        kills = 0; hurtFlash = 0;
        paused = false; over = false;
    }

    void press(int k) {
        if (k == KeyEvent.VK_ENTER) {
            if (over) reset();
            started = true;
            return;
        }
        if (!started || over) return;
        if (k == KeyEvent.VK_P) paused = !paused;
        if (paused) return;
        if ((k == KeyEvent.VK_SPACE || k == KeyEvent.VK_UP) && jump == 0) velocity = 18;
        if (k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_D) speed = Math.min(16, speed + 2);
        if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_A) speed = Math.max(8, speed - 2);
        if (k == KeyEvent.VK_F && ammo > 0 && reload == 0) {
            shoot();
            ammo--;
            reload = 12;
        }
    }

    // stone aims at the nearest enemy in front
    void shoot() {
        double sx = 290, sy = 375 - jump, dy = 0;
        Thing target = null;
        for (Thing t : things)
            if (t.enemy() && t.x > sx && t.x < W && (target == null || t.x < target.x))
                target = t;
        if (target != null) {
            double frames = Math.max(1, (target.x - sx) / (20 + speed + extraSpeed(target)));
            dy = (target.y + target.h / 2.0 - sy) / frames;
        }
        stones.add(new Stone(sx, sy, dy));
    }

    double extraSpeed(Thing t) {
        return t.type == DOG ? 2 + level * 0.3 : t.type == BIRD ? 4 : 0;
    }

    void update() {
        if (!started || paused || over) return;
        tick++;
        distance += speed;
        if (safeTime > 0) safeTime--;
        if (reload > 0) reload--;
        if (hurtFlash > 0) hurtFlash--;
        if (tick % 10 == 0) score++;
        level = 1 + score / 300;

        // jump
        jump += velocity;
        velocity -= 0.8;
        if (jump <= 0) { jump = 0; velocity = 0; }

        if (--spawnTime <= 0) spawn();

        for (Stone s : stones) { s.x += 20; s.y += s.dy; }
        stones.removeIf(s -> s.x > W || s.y > ROAD || s.y < 0);

        for (Popup p : popups) { p.y -= 1.5; p.life--; }
        popups.removeIf(p -> p.life <= 0);

        Rectangle player = new Rectangle(115, 325 - (int) jump, 165, 180);
        Iterator<Thing> it = things.iterator();
        while (it.hasNext()) {
            Thing t = it.next();
            t.x -= speed + extraSpeed(t);
            if (t.flash > 0) t.flash--;

            if (t.enemy() && hitByStone(t)) {
                t.hp--;
                t.flash = 6;
                if (t.hp <= 0) {
                    int points = 20 * t.maxHp;
                    score += points;
                    kills++;
                    popups.add(new Popup("KILL +" + points, t.x, t.y, Color.YELLOW));
                    it.remove();
                    continue;
                }
                popups.add(new Popup("-1 HP", t.x, t.y, Color.WHITE));
            }

            if (player.intersects(t.box())) {
                if (t.type == COIN) { score += 10; ammo++; }
                else if (t.type == HEART) health = Math.min(100, health + 25);
                else if (safeTime == 0) damage(t.type == CAR ? 30 : 20);
                it.remove();
            } else if (t.x + t.w < 0) {
                it.remove();
            }
        }

        if (health <= 0) {
            health = 0;
            over = true;
            best = Math.max(best, score);
        }
    }

    boolean hitByStone(Thing t) {
        Rectangle area = t.box();
        area.grow(12, 8);
        Iterator<Stone> it = stones.iterator();
        while (it.hasNext()) {
            Stone s = it.next();
            if (area.contains(s.x, s.y)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    void damage(int amount) {
        health -= amount;
        safeTime = 60;
        hurtFlash = 15;
        popups.add(new Popup("-" + amount, 190, 320 - jump, Color.RED));
    }

    void spawn() {
        int r = random.nextInt(100);
        if (r < 25) things.add(new Thing(DOG, W, ROAD - 40, 60, 40));
        else if (r < 45) things.add(new Thing(CAR, W, ROAD - 55, 90, 55));
        else if (r < 65) things.add(new Thing(BIRD, W, 360, 40, 30));
        else if (r < 90) {
            int y = random.nextBoolean() ? 450 : 260;
            for (int i = 0; i < 4; i++)
                things.add(new Thing(COIN, W + i * 40, y, 24, 24));
        } else things.add(new Thing(HEART, W, 280, 30, 30));
        spawnTime = Math.max(60, 100 - level * 6) + random.nextInt(35);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // level onujayi din / rat
        boolean night = level % 2 == 0;
        g2.setPaint(new GradientPaint(0, 0,
                night ? new Color(15, 20, 60) : new Color(110, 180, 240),
                0, 450,
                night ? new Color(90, 70, 130) : new Color(255, 225, 190)));
        g2.fillRect(0, 0, W, H);
        g2.setColor(night ? Color.WHITE : new Color(255, 215, 80));
        g2.fillOval(760, 120, 60, 60);

        drawBuildings(g2, 0.2, 110, 180, new Color(150, 160, 190));
        drawBuildings(g2, 0.5, 150, 100, new Color(80, 90, 125));

        g2.setColor(new Color(185, 180, 170));
        g2.fillRect(0, 440, W, 30);
        g2.setColor(new Color(60, 60, 65));
        g2.fillRect(0, 470, W, H - 470);
        g2.setColor(Color.WHITE);
        for (int x = -(int) (distance % 100); x < W; x += 100)
            g2.fillRect(x, 535, 50, 6);

        for (Thing t : things) {
            drawThing(g2, t);
            if (t.enemy()) drawEnemyHealth(g2, t);
        }

        g2.setColor(new Color(90, 70, 50));
        for (Stone s : stones) g2.fillOval((int) s.x - 7, (int) s.y - 7, 14, 14);

        // dhakka khele player jholmol korbe
        if (safeTime % 10 < 5) drawPlayer(g2);

        g2.setFont(new Font("SansSerif", Font.BOLD, 20));
        for (Popup p : popups) {
            g2.setColor(p.color);
            g2.drawString(p.text, (int) p.x, (int) p.y);
        }

        // damage khele screen lal hobe
        if (hurtFlash > 0) {
            g2.setColor(new Color(255, 0, 0, hurtFlash * 8));
            g2.fillRect(0, 0, W, H);
        }

        drawBoard(g2);
        g2.dispose();
    }

    void drawEnemyHealth(Graphics2D g2, Thing t) {
        int x = (int) t.x, y = (int) t.y - 16;
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(x, y, t.w, 6);
        g2.setColor(t.flash > 0 ? Color.WHITE : Color.RED);
        g2.fillRect(x, y, t.w * t.hp / t.maxHp, 6);
    }

    void drawBuildings(Graphics2D g2, double factor, int width, int minH, Color color) {
        double offset = distance * factor;
        long first = (long) (offset / width);
        for (long i = first; i <= first + W / width + 1; i++) {
            int x = (int) (i * width - offset);
            int h = minH + (int) ((i * 73 + 31) % 150);
            g2.setColor(color);
            g2.fillRect(x, 440 - h, width - 12, h);
            g2.setColor(new Color(255, 235, 150));
            for (int wy = 455 - h; wy < 420; wy += 30)
                for (int wx = x + 12; wx < x + width - 32; wx += 28)
                    g2.fillRect(wx, wy, 12, 16);
        }
    }

    void drawThing(Graphics2D g2, Thing t) {
        int x = (int) t.x, y = (int) t.y;
        if (t.type == DOG) {
            g2.setColor(new Color(150, 90, 40));
            g2.fillRoundRect(x + 10, y + 10, 45, 20, 10, 10);
            g2.fillOval(x, y, 24, 22);
            g2.fillRect(x + 15, y + 28, 6, 12);
            g2.fillRect(x + 45, y + 28, 6, 12);
            g2.setColor(Color.BLACK);
            g2.fillOval(x + 6, y + 6, 5, 5);
        } else if (t.type == CAR) {
            g2.setColor(new Color(200, 40, 40));
            g2.fillRoundRect(x, y + 20, 90, 25, 12, 12);
            g2.fillRoundRect(x + 20, y, 48, 30, 15, 15);
            g2.setColor(new Color(180, 225, 255));
            g2.fillRect(x + 27, y + 6, 33, 14);
            g2.setColor(Color.BLACK);
            g2.fillOval(x + 8, y + 33, 22, 22);
            g2.fillOval(x + 60, y + 33, 22, 22);
        } else if (t.type == BIRD) {
            g2.setColor(new Color(30, 30, 30));
            g2.fillOval(x, y + 8, 40, 18);
            int wing = tick % 20 < 10 ? y - 8 : y + 38;
            g2.fillPolygon(new int[]{x + 12, x + 24, x + 34},
                    new int[]{y + 16, wing, y + 16}, 3);
            g2.setColor(Color.ORANGE);
            g2.fillPolygon(new int[]{x, x - 10, x},
                    new int[]{y + 12, y + 17, y + 21}, 3);
        } else if (t.type == COIN) {
            g2.setColor(new Color(255, 200, 0));
            g2.fillOval(x, y, 24, 24);
            g2.setColor(new Color(170, 120, 0));
            g2.drawOval(x + 5, y + 5, 14, 14);
        } else {
            g2.setColor(new Color(230, 30, 80));
            g2.fillOval(x, y, 17, 17);
            g2.fillOval(x + 13, y, 17, 17);
            g2.fillPolygon(new int[]{x + 1, x + 29, x + 15},
                    new int[]{y + 12, y + 12, y + 30}, 3);
        }
    }

    void drawPlayer(Graphics2D g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(60, ROAD - 480 * 0.45 - jump);
        g2.scale(0.45, 0.45);

        // chaka
        for (int cx : new int[]{150, 450}) {
            g2.setStroke(new BasicStroke(9));
            g2.setColor(Color.BLACK);
            g2.drawOval(cx - 80, 320, 160, 160);
            g2.setStroke(new BasicStroke(3));
            g2.setColor(Color.GRAY);
            for (int i = 0; i < 4; i++) {
                double a = distance / 48 + i * Math.PI / 4;
                int dx = (int) (80 * Math.cos(a)), dy = (int) (80 * Math.sin(a));
                g2.drawLine(cx - dx, 400 - dy, cx + dx, 400 + dy);
            }
        }

        // frame
        g2.setStroke(new BasicStroke(8));
        g2.setColor(Color.RED);
        g2.drawPolygon(new int[]{150, 240, 270}, new int[]{400, 290, 400}, 3);
        g2.drawPolygon(new int[]{240, 400, 270}, new int[]{290, 290, 400}, 3);
        g2.drawLine(400, 290, 450, 400);
        g2.setColor(Color.BLACK);
        g2.drawLine(220, 280, 260, 280);
        g2.drawLine(400, 290, 390, 255);
        g2.drawLine(390, 255, 425, 255);

        // pa (pedal er sathe ghure)
        double angle = distance / 96;
        g2.setStroke(new BasicStroke(12, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(new Color(30, 60, 160));
        for (int side : new int[]{-1, 1}) {
            int fx = 270 + (int) (side * 25 * Math.cos(angle));
            int fy = 400 + (int) (side * 25 * Math.sin(angle));
            g2.drawPolyline(new int[]{235, 310, fx}, new int[]{270, 325, fy}, 3);
        }

        // shorir, haat, matha, helmet
        g2.setStroke(new BasicStroke(20, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(new Color(220, 60, 60));
        g2.drawLine(235, 270, 330, 195);
        g2.setStroke(new BasicStroke(9, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(new Color(240, 190, 150));
        g2.drawLine(330, 195, 420, 255);
        g2.fillOval(335, 150, 40, 40);
        g2.setColor(Color.ORANGE);
        g2.fillArc(332, 146, 46, 42, 0, 180);
        g2.dispose();
    }

    void drawBoard(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRoundRect(15, 15, 370, 122, 15, 15);
        g2.setColor(Color.GRAY);
        g2.fillRect(100, 27, 200, 16);
        g2.setColor(health > 40 ? Color.GREEN : Color.RED);
        g2.fillRect(100, 27, health * 2, 16);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.drawString("Health", 30, 41);
        g2.drawString(health + "%", 310, 41);
        g2.drawString("Score: " + score + "   Best: " + best + "   Level: " + level, 30, 68);
        g2.drawString("Pathor: " + ammo + "   Speed: " + (int) speed
                + "   " + (int) (distance / 50) + " m", 30, 95);
        g2.drawString("Enemy Kill: " + kills, 30, 122);

        String title = null, info = "";
        if (!started) {
            title = "CITY BICYCLE GAME";
            info = "Enter = shuru";
        } else if (over) {
            title = "GAME OVER";
            info = "Score: " + score + "   Kill: " + kills + "   |   Enter = abar khelo";
        } else if (paused) {
            title = "PAUSE";
            info = "P = abar chalu";
        }
        if (title == null) return;

        g2.setColor(new Color(0, 0, 0, 190));
        g2.fillRoundRect(150, 150, 600, 200, 25, 25);
        g2.setColor(Color.YELLOW);
        g2.setFont(new Font("SansSerif", Font.BOLD, 44));
        center(g2, title, 210);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
        center(g2, info, 255);
        center(g2, "Space/Up = jump     F = pathor chhoro     P = pause", 295);
        center(g2, "Right/D = speed barao     Left/A = speed komao", 325);
    }

    void center(Graphics2D g2, String text, int y) {
        g2.drawString(text, (W - g2.getFontMetrics().stringWidth(text)) / 2, y);
    }
}