package ui;

import javax.swing.*;
import java.awt.*;


/**
 * JPanel with rounded corners and drop shadow
 */
public class RoundedPanel extends JPanel{
    private static final int SHADOW_OFFSET = 4;
    private static final int ARC_WIDTH = 20;
    private static final int ARC_HEIGHT = 20;
    protected static final Font ROBOTO_FONT = new Font("Roboto", Font.PLAIN, 18);

    /**
     * EFFECTS: Constructs a non-opaque rounded panel component
     *          with a white background
     */
    public RoundedPanel() {
        setOpaque(false);
        setBackground(Color.WHITE);
    }


    /**
     * REQUIRES: g is not null
     * MODIFES : this
     * EFFECTS : Makes the panel appear on screen with set
     *           shadow and border configs + corner smoothing
     */
    @Override
    protected void paintComponent(Graphics g) {
        int width = getWidth();
        int height = getHeight();

        Graphics2D graphics2d = (Graphics2D) g.create();

        graphics2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        graphics2d.setColor(new Color(0,0,0,30));
        graphics2d.fillRoundRect(SHADOW_OFFSET,SHADOW_OFFSET, 
                width - SHADOW_OFFSET*2, height - SHADOW_OFFSET*2, ARC_WIDTH, ARC_HEIGHT);

        graphics2d.setColor(getBackground());
        graphics2d.fillRoundRect(0,
                                 0,
                                 width - SHADOW_OFFSET * 2,
                                 height -  SHADOW_OFFSET*2,
                                 ARC_WIDTH,
                                 ARC_HEIGHT);

        graphics2d.dispose();
        super.paintComponent(g);
    }
}
