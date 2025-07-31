package ui;

import javax.swing.*;
import java.awt.*;

/**
 * The main background frame of the application
 */
public class MainFrame extends JFrame{

    /**
     * Constructs a JFrame with default size 1024x720px
     */
    public MainFrame() {
        super("Portfolio Analyzer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1024, 720);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        add(new MainPanel(), BorderLayout.CENTER);

        PortfolioCard left = new PortfolioCard();
        BottomRightCard bottomRight = new BottomRightCard();
        TopRightCard topRight = new TopRightCard();

        javax.swing.JSplitPane verticalSplit = new javax.swing.JSplitPane(
            javax.swing.JSplitPane.VERTICAL_SPLIT, topRight, bottomRight);
        verticalSplit.setResizeWeight(0.5);               // 50 % / 50 %
        verticalSplit.setDividerSize(6);

        javax.swing.JSplitPane mainSplit = new javax.swing.JSplitPane(
                javax.swing.JSplitPane.HORIZONTAL_SPLIT, left, verticalSplit);
        mainSplit.setResizeWeight(0.5);                   // 50 % / 50 %
        mainSplit.setDividerSize(6);

        add(mainSplit);

    }

    public static void main(String [] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
