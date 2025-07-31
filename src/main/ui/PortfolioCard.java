package ui;

import model.Portfolio;
import model.Stock;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/**
 * Left-hand card: ticker list + add / delete stubs.
 *
 * Emits selection events via addTickerSelectionListener.
 */
public class PortfolioCard extends CardPanel {

    private final Portfolio portfolio;
    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);

    private Consumer<String> selectionListener = t -> {
    };

    /**
     * REQUIRES: portfolio is not null
     * MODIFIES: this
     * EFFECTS : constructs the card, populates list from portfolio,
     *           and installs buttons to mutate the same portfolio
     */
    public PortfolioCard(Portfolio portfolio) {
        super(""); 
        this.portfolio = portfolio;
        rebuildModel();

        setLayout(new BorderLayout(6, 6));

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting())
                selectionListener.accept(list.getSelectedValue());
        });

        JButton add = new JButton("+");
        JButton remove = new JButton("–");
        add.addActionListener(e -> stubAdd());
        remove.addActionListener(e -> stubRemove());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        buttons.add(add);
        buttons.add(remove);

        add(new JScrollPane(list), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

     /**
     * REQUIRES: consumer is not null
     * MODIFIES: this
     * EFFECTS : registers consumer to be invoked with the selected ticker
     *           whenever the selection changes
     */
    public void addTickerSelectionListener(Consumer<String> consumer) {
        selectionListener = consumer;
    }

    /** 
     * MODIFIES: this
     * EFFECTS : adds element to model
    */
    public void addTicker(String t) {
        model.addElement(t);
    }

    /**
     * MODIFIES: this
     * EFFECTS : if ticker is not null, blank, and in portfolio, 
     *           add stock to portfolio and rebuild model
    */
    private void stubAdd() {
        String ticker = JOptionPane.showInputDialog(this, "Enter ticker (ALL CAPS)");
        
        if(ticker == null || ticker.isBlank() || portfolio.contains(ticker)) {
            return;
        }

        portfolio.addStock(new Stock(ticker));
        rebuildModel();
    }

    /**
     * MODIFIES: this
     * EFFECTS : delete selected stock from both portfolio and list model
    */
    private void stubRemove() {
        int index = list.getSelectedIndex();

        if(index < 0) {
            return;
        }

        String ticker = model.getElementAt(index);
        portfolio.removeStock(ticker);
        rebuildModel();
    }

    /**
     * MODIFIES: this
     * EFFECTS : repopulate JList from portfolio content
     */
    private void rebuildModel() {
        model.clear();
        for (Stock stock : portfolio.getPortfolioList()) {
            model.addElement(stock.getTicker());
        }
    }
}
