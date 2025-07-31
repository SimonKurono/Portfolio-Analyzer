package ui;

import javax.swing.*;
import java.awt.*;

/**
 * The main background frame of the application
 */
public class MainFrame extends JFrame {

    /**
     * Constructs a JFrame with default size 1024x720px
     */
    public MainFrame() {
        super("Portfolio Analyzer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1024, 720);
        setLocationRelativeTo(null);

        PortfolioCard left = new PortfolioCard();
        ChartCard topR = new ChartCard();
        StatsCard bottomR = new StatsCard();

        // demo seed data
        left.addTicker("AAPL");
        left.addTicker("MSFT");
        left.addTicker("TSLA");

        // selection → update right cards
        left.addTickerSelectionListener(ticker -> {
            if (ticker != null) {
                topR.showPlaceholder(ticker);
                bottomR.showPlaceholder(ticker);
            }
        });

        javax.swing.JSplitPane verticalSplit = new javax.swing.JSplitPane(
                javax.swing.JSplitPane.VERTICAL_SPLIT, topR, bottomR);
        verticalSplit.setResizeWeight(0.5);
        verticalSplit.setDividerSize(6);

        javax.swing.JSplitPane mainSplit = new javax.swing.JSplitPane(
                javax.swing.JSplitPane.HORIZONTAL_SPLIT, left, verticalSplit);
        mainSplit.setResizeWeight(0.5);
        mainSplit.setDividerSize(6);

        add(mainSplit);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
