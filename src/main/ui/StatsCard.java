package ui;

import analysis.MovingAverageStrategy;
import analysis.Recommendation;
import model.Stock;
import model.PriceBar;

import javax.swing.*;

import java.awt.*;
import java.text.DecimalFormat;
import java.util.List;

public class StatsCard extends CardPanel {
    
    private final JLabel latestVal = new JLabel("--");
    private final JLabel avgVal    = new JLabel("--");
    private final JLabel maxVal    = new JLabel("--");
    private final JLabel minVal    = new JLabel("--");
    private final JLabel badge     = new JLabel("—");

    private final DecimalFormat df = new DecimalFormat("#,##0.00");

    private final MovingAverageStrategy strat =
            new MovingAverageStrategy(15, 52, 0.008);

     /**
     * MODIFIES: this
     * EFFECTS : constructs an empty stats card with placeholder values.
     */
    public StatsCard() {
        super("");
        removeAll();
        setLayout(new BorderLayout(4,4));

        JPanel grid = new JPanel(new GridLayout(4,2,4,2));
        grid.add(new JLabel("Latest")); 
        grid.add(latestVal);
        grid.add(new JLabel("Average")); 
        grid.add(avgVal);
        grid.add(new JLabel("High")); 
        grid.add(maxVal);
        grid.add(new JLabel("Low"));
        grid.add(minVal);

        badge.setOpaque(true);
        badge.setHorizontalAlignment(JLabel.CENTER);
        badge.setFont(badge.getFont().deriveFont(Font.BOLD));
        badge.setBorder(BorderFactory.createEmptyBorder(4,0,4,0));

        add(grid, BorderLayout.CENTER);
        add(badge, BorderLayout.SOUTH);

    }

     /**
     * REQUIRES: stock may be null
     * MODIFIES: this (UI labels & badge)
     * EFFECTS : If stock is null or has no history, shows
     *           placeholders; otherwise updates all statistic labels and the
     *           recommendation badge based on stock's price history.
     */
    public void showStock(Stock stock) {
        if (stock == null || stock.getPriceHistory().isEmpty()) {
            reset();
            return;
        }

        List<PriceBar> hist = stock.getPriceHistory();
        latestVal.setText(df.format(hist.get(hist.size() - 1).getClose()));
        avgVal.setText(df.format(stock.getAvgClose(hist)));
        maxVal.setText(df.format(stock.getMaxClose(hist)));
        minVal.setText(df.format(stock.getMinClose(hist)));

        Recommendation rec = strat.analyze(stock);

        switch (rec) {
            case BUY -> setBadge("Buy", new Color(0x2E7D32));
            case SELL -> setBadge("Sell", new Color(0xC62828));
            default -> setBadge("Hold", new Color(0x616161));
        }
    }

    /**
     * MODIFIES: this (UI labels & badge)
     * EFFECTS : sets all stat labels to "--" and the badge to neutral.
     */
    private void reset() {
        latestVal.setText("--");
        avgVal.setText("--");
        minVal.setText("--");
        maxVal.setText("--");
        
        setBadge("-", new Color(0x9E9E9E));
                
    }

     /**
     * REQUIRES: text and color != null
     * MODIFIES: this (badge label)
     * EFFECTS : updates the badge text and background colour.
     */
    private void setBadge(String rec, Color color) {
        badge.setText(rec);
        badge.setBackground(color);
        badge.setForeground(Color.WHITE);
    }
}
