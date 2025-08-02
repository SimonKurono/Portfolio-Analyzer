package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Rounded white “card” with a subtle shadow.
 */
public class RoundedCard extends JPanel {

    /*── Visual constants ───────────────────────────*/
    private static final int ARC = 16;               // corner radius
    private static final int SHADOW_SIZE = 6;        // blur distance
    private static final Color SHADOW = new Color(0, 0, 0, 35);

    /**
     * REQUIRES: none
     * MODIFIES: this
     * EFFECTS : sets opaque = false because we paint the background manually.
     */
    public RoundedCard() {
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
    }

    /*── custom paint ───────────────────────────────*/

    /**
     * REQUIRES: g ≠ null (Swing contract)
     * MODIFIES: g
     * EFFECTS : paints drop-shadow then white rounded rectangle.
     */
    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        /* shadow rectangle (slightly offset down/right) */
        g2.setColor(SHADOW);
        g2.fillRoundRect(SHADOW_SIZE,
                         SHADOW_SIZE,
                         w - SHADOW_SIZE * 2,
                         h - SHADOW_SIZE * 2,
                         ARC, ARC);

        /* main white card */
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, w - SHADOW_SIZE, h - SHADOW_SIZE, ARC, ARC);

        g2.dispose();
        super.paintComponent(g);   // lay out children
    }
}
