package ui;

import model.CsvLoader;
import model.Portfolio;
import model.Stock;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.function.Consumer;

/**
 * Left-hand card: ticker list + add / delete stubs.
 *
 * Emits selection events via addTickerSelectionListener.
 */
public class PortfolioCard extends RoundedCard {

    private final Portfolio portfolio;
    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);

    private Consumer<String> selectionListener = t -> {
    };

    /**
     * REQUIRES: portfolio is not null
     * MODIFIES: this
     * EFFECTS : constructs the card, populates list from portfolio,
     * and installs buttons to mutate the same portfolio
     */
    public PortfolioCard(Portfolio portfolio) {
        super();
        this.portfolio = portfolio;
        rebuildModel();

        setLayout(new BorderLayout(6, 6));

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectionListener.accept(list.getSelectedValue());
            }
        });

        add(new JScrollPane(list), BorderLayout.CENTER);
        add(addButtons(), BorderLayout.SOUTH);
    }

    /**
     * EFFECTS: Helper method which creates buttons
     *          for saving, loading, adding, removing
     *          stocks from portfolio. Returns a JPanel of
     *          all buttons
     */
    public JPanel addButtons() {
        JButton add = new JButton("+");
        JButton remove = new JButton("–");
        JButton uploadCSV = new JButton("Upload Stock CSV");
        JButton save = new JButton("Save");
        JButton load = new JButton("Load");
        
        UiStyle.styleFlatButton(add);
        UiStyle.styleFlatButton(remove);
        UiStyle.styleFlatButton(uploadCSV);
        UiStyle.styleFlatButton(load);
        UiStyle.styleFlatButton(save);

        add.addActionListener(e -> stubAdd());
        remove.addActionListener(e -> stubRemove());
        uploadCSV.addActionListener(e -> stubUpload());
        save.addActionListener(e -> stubSave());
        load.addActionListener(e -> stubLoad());
        

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        buttons.add(add);
        buttons.add(remove);
        buttons.add(uploadCSV);
        buttons.add(save);
        buttons.add(load);

        return buttons;
    }

    /**
     * REQUIRES: consumer is not null
     * MODIFIES: this
     * EFFECTS : registers consumer to be invoked with the selected ticker
     * whenever the selection changes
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
     * add stock to portfolio and rebuild model
     */
    private void stubAdd() {
        String ticker = JOptionPane.showInputDialog(this, "Enter ticker (ALL CAPS)");

        if (ticker == null || ticker.isBlank() || portfolio.contains(ticker)) {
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

        if (index < 0) {
            return;
        }

        String ticker = model.getElementAt(index);
        portfolio.removeStock(ticker);
        rebuildModel();
    }

    /**
     * MODIFIES: this, portfolio
     * EFFECTS : Shows a dialog box with file chooser for user to
     *           upload csv file of a stock
     */
    private void stubUpload() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File inputFile = chooser.getSelectedFile();
        if (inputFile == null || !inputFile.isFile()) {
            JOptionPane.showMessageDialog(null, "No file selected.");
            return;
        }

        Path targetDir = Paths.get(
                "C:\\Users\\simon_pl19nc8\\OneDrive\\Desktop\\School\\CPSC210\\Project\\ProjectStarter\\data");
        try {
            Files.createDirectories(targetDir);
            Path dest = targetDir.resolve(inputFile.getName());
            Files.copy(inputFile.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);

            String ticker = stripExtension(inputFile.getName()).toUpperCase();

            Stock stock = CsvLoader.load(dest, ticker);
            portfolio.addStock(stock);

        } catch (Exception e) {
            e.printStackTrace();
        }

        rebuildModel();
    }

    /**
     * REQUIRES: user selects a destination via JFileChooser
     * MODIFIES: file system
     * EFFECTS : writes current portfolio to chosen file; shows an
     *           error dialog if saving fails
     */
    private void stubSave() {
        JFileChooser fc = new JFileChooser();
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try {
            savePortfolio(portfolio, fc.getSelectedFile().toPath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Save failed:\n" + ex.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * REQUIRES: user selects a valid portfolio JSON file
     * MODIFIES: portfolio, this
     * EFFECTS : loads portfolio from disk, replaces in-memory contents,
     * refreshes the ticker list; shows an error dialog on failure
     */
    private void stubLoad() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try {
            Portfolio loaded = loadPortfolio(fc.getSelectedFile().toPath());
            portfolio.clear();
            loaded.getPortfolioList().forEach(portfolio::addStock);
            rebuildModel();
            list.clearSelection(); // avoid null-selection NPE
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Load failed:\n" + ex.getMessage(),
                    "Load Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * EFFECTS: Ensures uploaded file only has one file extension
     */
    private static String stripExtension(String name) {
        int dot = name.lastIndexOf('.');
        return (dot == -1) ? name : name.substring(0, dot);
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

    /**
     * REQUIRES: portfolio != null, path writable
     * MODIFIES: file system at path
     * EFFECTS : writes portfolio as JSON via JsonWriter
     */
    private static void savePortfolio(Portfolio portfolio, Path path) throws Exception {
        JsonWriter jw = new JsonWriter(path.toString());
        jw.open();
        jw.write(portfolio);
        jw.close();
    }

    /**
     * REQUIRES: file at path contains valid portfolio JSON
     * MODIFIES: none
     * EFFECTS : returns a new Portfolio read via JsonReader
     */
    private static Portfolio loadPortfolio(Path path) throws Exception {
        JsonReader jr = new JsonReader(path.toString());
        return jr.read();
    }

    /**
     * REQUIRES: portfolio may have changed externally
     * MODIFIES: this
     * EFFECTS : rebuilds the ticker JList from the current portfolio state.
     */
    public void rebuildForExternalChange() {
        rebuildModel();
    }

}
