package ui;

import ui.PortfolioPanel;
import ui.GraphPanel;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window for the Portfolio Stock Analyzer
 */
public class MainFrame extends JFrame{

    /**
     * EFFECTS: Constructs the main window, sets up all frame properties
     */
    public MainFrame() {
        super("Stock Portfolio Analyzer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1024, 768);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        add(new PortfolioPanel(), BorderLayout.WEST);

        // TODO: add Portfolio Panel, Graph Panel
        // add the portfolio list on the left
        add(new PortfolioPanel(), BorderLayout.WEST);
        // add the graph placeholder in the center
        add(new GraphPanel(), BorderLayout.CENTER);
        // TODO: add any info‑cards panel on the right

        pack();

    }

}
