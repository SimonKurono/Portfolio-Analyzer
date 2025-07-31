package ui;

public class StatsCard extends CardPanel{
    
    public StatsCard() {
        super("Statistics");
    }

    public void showPlaceholder(String t) {
        removeAll();

        add(new javax.swing.JLabel("Stats for " + t, javax.swing.JLabel.CENTER),
                java.awt.BorderLayout.CENTER);
        
        revalidate();
        repaint();
    }
}
