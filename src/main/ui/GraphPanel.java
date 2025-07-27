package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Placeholder planel for future graph
 */
public class GraphPanel extends RoundedPanel{

    /**
     * EFFECTS: Contrustcs a  panel with a centeredt placeholder label
     */
    public GraphPanel() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());
        JLabel placeholder = new JLabel("<< Graph Placeholder >>", SwingConstants.CENTER);
        placeholder.setFont(ROBOTO_FONT.deriveFont(16f));
        add(placeholder, BorderLayout.CENTER);
    }   
}   
