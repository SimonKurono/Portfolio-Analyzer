package ui;

import javax.swing.*;
import java.awt.*;

public class Card extends JPanel {
    private static final int ARC = 16;

    public Card() {
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
    }

    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), ARC, ARC);
        g2.setColor(new Color(0,0,0,30));
        g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, ARC, ARC);
        g2.dispose();
    }
}
