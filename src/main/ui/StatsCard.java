package ui;

import javax.swing.*;
import java.awt.*;

public class StatsCard extends Card {
    public void showPlaceholder(String t) { 
        removeAll(); 
        add(new JLabel("Stats for "+t)); 
        revalidate(); 
        repaint();
    }
}