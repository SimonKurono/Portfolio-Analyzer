package ui;

import ui.PortfolioPanel;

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
        pack();

    }

}
