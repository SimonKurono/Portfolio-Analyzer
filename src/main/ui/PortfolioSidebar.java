package ui;

import javax.swing.*;
import java.awt.*;

public class PortfolioSidebar extends Card {
    public PortfolioSidebar() { add(new JLabel("Tickers list coming")); }
    public void addTickerSelectionListener(java.util.function.Consumer<String> c) {}
    public void addCsvImportedListener(java.util.function.Consumer<java.io.File> c) {}
    public void triggerCsvImport() {}  // to be implemented
}