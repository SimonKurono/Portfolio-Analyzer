package ui;

import javax.swing.*;
import java.awt.*;

public class ChartCard extends Card {
    public void showPlaceholder(String t) {
        removeAll();
        add(new JLabel("Chart for " + t));
        revalidate();
        repaint();
    }
}
