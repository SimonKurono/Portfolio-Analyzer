package ui;

import ui.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;


public class HeaderCard extends Card {
    public HeaderCard(Consumer<Void> addCsvAction) {
        JLabel logo  = new JLabel("●");
        logo.setForeground(MainFrame.ACCENT);
        logo.setFont(new Font("Dialog", Font.BOLD, 24));

        JLabel title = new JLabel("Portfolio Analyzer");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));

        JButton addCsv = new JButton("+ Add CSV");
        addCsv.addActionListener(e -> addCsvAction.accept(null));

        setLayout(new BorderLayout(8,0));
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8,0));
        left.setOpaque(false);
        left.add(logo); left.add(title);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8,0));
        right.setOpaque(false);
        right.add(addCsv);
        right.add(new JLabel("👤"));   // avatar placeholder

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.EAST);
    }
}
