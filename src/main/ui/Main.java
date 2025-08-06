package ui;

import javax.swing.SwingUtilities;

import model.EventLog;
import model.Event;

public class Main {
    public static void main(String[] args) {
        // print the log when the JVM is about to exit
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            for (Event e : EventLog.getInstance()) {
                System.out.println(e);
            }
        }));

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}

