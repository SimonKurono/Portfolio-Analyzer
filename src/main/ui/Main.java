package ui;

import javax.swing.SwingUtilities;

public class Main {
    /**
     * EFFECTS: runs the program by creating a new portfolio app
     */
    public static void main(String[] args) throws Exception {
        new PortfolioApp();

        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
