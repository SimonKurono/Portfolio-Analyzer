package ui;

import model.Portfolio;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/**
 * Left-hand card: ticker list + add / delete stubs.
 *
 * Emits selection events via addTickerSelectionListener.
 */
public class PortfolioCard extends CardPanel {

    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);

    // Callback to MainFrame
    private Consumer<String> selectionListener = t -> {
    };

    public PortfolioCard() {
        super(""); 
        removeAll(); 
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
     * public API
    */
    public void addTickerSelectionListener(Consumer<String> c) {
        selectionListener = c;
    }

    /** 
     * TEMP helper so MainFrame can seed data. 
    */
    public void addTicker(String t) {
        model.addElement(t);
    }

    /**
     * stub actions
    */
    private void stubAdd() {
        JOptionPane.showMessageDialog(this, "CSV import later");
    }

    /**
     * stub actions
    */
    private void stubRemove() {
        int i = list.getSelectedIndex();
        if (i >= 0)
            model.remove(i);
    }
}
