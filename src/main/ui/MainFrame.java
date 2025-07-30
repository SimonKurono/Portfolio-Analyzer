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

    }

    public static void main(String [] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
