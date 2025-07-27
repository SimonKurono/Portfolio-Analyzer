package ui;

import javax.swing.*;

import model.CsvLoader;

import java.awt.*;
import java.io.IOException;

/**
 * Panel showing the user's portfolio (tickers) + controls
 * (add, remove, filter)
 */
public class PortfolioPanel extends RoundedPanel{
    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);
    

    /**
     * MODIFIES: this
     * EFFECTS : Creates a new JPanel for the portfolio
     *           section
     */
    public PortfolioPanel() {
        setLayout(new BorderLayout(10,10));
        setBackground(Color.WHITE);
        
        JLabel title = new JLabel("Portfolio");

        title.setFont(ROBOTO_FONT.deriveFont(Font.BOLD, 16f));
        add(title, BorderLayout.NORTH);

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        buttons.setOpaque(false);
        JButton addButton = new JButton("Add...");
        JButton removeButton = new JButton("Remove...");
        JButton filterButton = new JButton("Filter...");

        buttons.add(addButton);
        buttons.add(removeButton);
        buttons.add(filterButton);
        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> onAdd());
        removeButton.addActionListener(e -> onRemove());
        filterButton.addActionListener(e -> onFilter());
    }

    /**
     * MODIFIES: this, Stocks in Portolio
     * EFFECTS : Calls CSV loader to load a stock into portfolio
     */
    private void onAdd() {
        String [] choices = {"AAPL", "AMZN", "META", "MSFT", "TSLA"};
        String ticker = (String) JOptionPane.showInputDialog(this, "Choose Stock:","Add Stock",
        JOptionPane.PLAIN_MESSAGE, null, choices, choices[0]);

        if(ticker != null && !model.contains(ticker)) {
            try {
                CsvLoader.loadFromDataFolder(ticker);
                model.addElement(ticker);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Could not load " + ticker 
                            + ": " + e.getMessage(), "Load Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * MODIFIES: Stocks in portfolio 
     * EFFECTS : Removes a stock from portfolio
     */
    private void onRemove() {
        String selected = list.getSelectedValue();
        if(selected != null) {
            model.removeElement(selected);
        }
    }

    /**
     * EFFECTS: Displays only stock that match filter criteria
     */
    private void onFilter() {
        String text = JOptionPane.showInputDialog(this, "Show tickers containing:", "");
        if (text != null) {
            for(int i = model.getSize()-1; i >= 0; i--) {
                if (!model.getElementAt(i).contains(text)) {
                    model.remove(i);
                }
            }
        }
    }
}
