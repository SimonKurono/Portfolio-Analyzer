package ui;

public class ChartCard extends CardPanel{
    public ChartCard() {
        super("Chart");
    }

    public void showPlaceholder(String t) {
        removeAll();
        add(new javax.swing.JLabel("Chart for " + t, javax.swing.JLabel.CENTER),
            java.awt.BorderLayout.CENTER);
        revalidate(); 
        repaint();
    }
}
