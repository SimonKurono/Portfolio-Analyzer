package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Create a main panel to display content
 */
public class MainPanel extends JPanel {

    /**
     * MODIFIES: this
     * EFFECTS : Constructs a simple main panel to display content
     */
    public MainPanel() {
        super(new BorderLayout());
        add(new JLabel("Hello UI", JLabel.CENTER), BorderLayout.CENTER);
    }
}
