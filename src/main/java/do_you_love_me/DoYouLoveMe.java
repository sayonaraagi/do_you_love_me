package do_you_love_me;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class SuccessFrame extends JFrame {

    public SuccessFrame() {
        setTitle("Love Forever ❤️");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel finalLabel = new JLabel();
        finalLabel.setHorizontalAlignment(SwingConstants.CENTER);
        // Гифка для случая "Yes"
        finalLabel.setText("<html><div style='text-align: center;'>" +
                "<img src='file:cat_yes.gif' width='350' height='350'><br>" +
                "<h1 style='color: #EF00A3; font-family: Verdana; font-size: 24px;'>" +
                "I Love You Too!❤️</h1></div></html>");
        add(finalLabel);
    }
}

class SadFrame extends JFrame {

    public SadFrame() {
        setTitle("So sad!");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(20, 20, 20));

        JLabel finalLabel = new JLabel();
        finalLabel.setHorizontalAlignment(SwingConstants.CENTER);

        finalLabel.setText("<html><div style='text-align: center;'>" +
                "<img src='file:sad_cat.gif' width='350' height='350'><br>" +
                "<h1 style='color: #00FF00; font-family: Verdana; font-size: 24px;'>" +
                "So saaaadd!!!<br><span style='color: white;'>But you still love me, right?❤️</span></h1></div></html>");
        add(finalLabel);
    }
}

public class DoYouLoveMe extends JFrame {
    private JLabel background;
    private JLabel centerGif;
    private RoundedButton yesButton;
    private RoundedButton noButton;
    private JLabel question;
    private Timer moveTimer;

    public DoYouLoveMe() {
        setTitle("Love Project ❤️");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        background = new JLabel();
        setContentPane(background);
        background.setLayout(null);

        centerGif = new JLabel();
        centerGif.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(centerGif);

        question = new JLabel();
        question.setHorizontalAlignment(SwingConstants.CENTER);
        background.add(question);

        yesButton = new RoundedButton("Yes");
        yesButton.setBackground(new Color(239, 0, 163));
        yesButton.setForeground(Color.WHITE);
        yesButton.setFont(new Font("Verdana", Font.BOLD, 15));
        yesButton.addActionListener(e -> {
            this.dispose();
            new SuccessFrame().setVisible(true);
        });
        background.add(yesButton);

        noButton = new RoundedButton("No");
        noButton.setBackground(new Color(239, 0, 163));
        noButton.setForeground(Color.WHITE);
        noButton.setFont(new Font("Verdana", Font.BOLD, 15));
        noButton.addActionListener(e -> {
            this.dispose();
            new SadFrame().setVisible(true);
        });
        background.add(noButton);

        background.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                Point mousePos = e.getPoint();
                Point btnPos = noButton.getLocation();
                double distance = mousePos.distance(
                        btnPos.x + noButton.getWidth() / 2.0,
                        btnPos.y + noButton.getHeight() / 2.0
                );
                if (distance < 90) startSmoothMove();
            }
        });

        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                layoutUI();
            }
        });

        setLocationRelativeTo(null);
    }

    private void startSmoothMove() {
        if (moveTimer != null) moveTimer.stop();
        int w = background.getWidth(), h = background.getHeight();

        Rectangle forbidGif = centerGif.getBounds();
        Rectangle forbidText = question.getBounds();
        Rectangle forbidYes = yesButton.getBounds();
        forbidYes.grow(30, 30);

        int targetX, targetY;
        Rectangle targetRect;
        do {
            targetX = (int) (Math.random() * (w - noButton.getWidth()));
            targetY = (int) (Math.random() * (h - noButton.getHeight()));
            targetRect = new Rectangle(targetX, targetY, noButton.getWidth(), noButton.getHeight());
        } while (targetRect.intersects(forbidGif) || targetRect.intersects(forbidText) || targetRect.intersects(forbidYes));

        final int fX = targetX, fY = targetY;
        moveTimer = new Timer(20, e -> {
            int cx = noButton.getX(), cy = noButton.getY();
            int dx = fX - cx, dy = fY - cy;
            if (Math.abs(dx) < 2 && Math.abs(dy) < 2) {
                noButton.setLocation(fX, fY);
                ((Timer)e.getSource()).stop();
            } else {
                noButton.setLocation(cx + dx/4 + (dx>0?1:-1), cy + dy/4 + (dy>0?1:-1));
            }
        });
        moveTimer.start();
    }

    private void layoutUI() {
        int w = background.getWidth(), h = background.getHeight();
        background.setText("<html><img src='file:hearts.gif' width='" + w + "' height='" + h + "'></html>");

        int gSize = 180;
        centerGif.setBounds((w - gSize) / 2, (h - gSize) / 2 - 50, gSize, gSize);
        centerGif.setText("<html><img src='file:cat_love.gif' width='" + gSize + "' height='" + gSize + "'></html>");

        question.setBounds(0, h - 250, w, 100);
        question.setText("<html><div style='text-align: center; color: #000000; " +
                "font-family: Verdana; font-size: 36px; font-weight: bold; " +
                "text-shadow: 0 0 5px #EF00A3, 0 0 15px #EF00A3, 0 0 30px #EF00A3;'>" +
                "Do you love me?</div></html>");

        int bw = 110, bh = 45, by = h - 120;
        yesButton.setBounds(w/2 - bw - 15, by, bw, bh);
        if (moveTimer == null) noButton.setBounds(w/2 + 15, by, bw, bh);
    }

    class RoundedButton extends JButton {
        public RoundedButton(String label) {
            super(label);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isPressed() ? getBackground().darker() :
                    (getModel().isRollover() ? getBackground().brighter() : getBackground()));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 40, 40);
            super.paintComponent(g);
            g2.dispose();
        }
    }
}