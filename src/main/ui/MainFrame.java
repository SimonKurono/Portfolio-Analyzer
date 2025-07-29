package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Application shell – orchestrates the header, split‑pane centre, and footer.
 * All visual regions are now separate card‑style components (rounded edges).
 */
public class MainFrame extends JFrame {

    public static final Color ACCENT = new Color(0x6A0DAD);
    public static final Dimension MIN_SIZE = new Dimension(1024, 720);

    // Simple domain objects – you’ll wire your real model later
    private final PortfolioSidebar   sidebar  = new PortfolioSidebar();
    private final ChartCard          chart    = new ChartCard();
    private final StatsCard          stats    = new StatsCard();
    private final FooterCard         footer   = new FooterCard();

    public MainFrame() {
        super("Portfolio Analyzer");

        LookAndFeelUtil.installNimbusWithRoboto();
        setMinimumSize(MIN_SIZE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Wiring callbacks
        sidebar.addTickerSelectionListener(ticker -> {
            // TODO fetch Stock s = portfolio.getStockByTicker(ticker);
            chart.showPlaceholder(ticker);
            stats.showPlaceholder(ticker);
        });
        sidebar.addCsvImportedListener(file -> footer.setStatus("Imported " + file.getName()));

        add(new HeaderCard(event -> sidebar.triggerCsvImport()), BorderLayout.NORTH);
        add(composeSplitPane(),                                BorderLayout.CENTER);
        add(footer,                                            BorderLayout.SOUTH);
    }

    private JSplitPane composeSplitPane() {
        JSplitPane rightSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, chart, stats);
        rightSplit.setResizeWeight(0.7);
        rightSplit.setDividerSize(6);
        rightSplit.setOneTouchExpandable(true);

        JSplitPane mainSplit  = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, sidebar, rightSplit);
        mainSplit.setResizeWeight(0.2);
        mainSplit.setDividerSize(6);
        mainSplit.setOneTouchExpandable(true);
        return mainSplit;
    }

    // Quick test harness --------------------------------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
