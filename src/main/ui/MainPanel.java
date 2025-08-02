package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Create a main panel to display content
 */
public class MainPanel extends JPanel {

    public MainPanel() {
        super(new BorderLayout());
        add(new JLabel("Hello UI", JLabel.CENTER), BorderLayout.CENTER);
    }
}
