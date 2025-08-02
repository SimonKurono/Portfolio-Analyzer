package ui;

import javax.swing.*;
import javax.swing.filechooser.FileSystemView;

import java.awt.*;
import java.time.LocalDate;

import model.PriceBar;
import model.Stock;
import model.CsvLoader;
import model.Portfolio;
import model.CsvLoader;

/**
 * The main background frame of the application
 */
public class MainFrame extends JFrame {

    private final Portfolio portfolio = new Portfolio();
    
    /**
     * MODIFIES: this
     * EFFECTS : Constructs a JFrame with default size 1024x720px
     */
    public MainFrame() {
        super("Portfolio Analyzer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1024, 720);
        setLocationRelativeTo(null);

        // demo seed data
        seedDemoStocks();

        PortfolioCard left = new PortfolioCard(portfolio);
        ChartCard chartCard = new ChartCard();
        StatsCard statCard = new StatsCard();

        

        left.addTickerSelectionListener(ticker -> {
            if(ticker == null) {
                return;
            }
            Stock stock = portfolio.getStockByTicker(ticker);
            if(stock != null) {
                chartCard.showPlaceholder(ticker);
                statCard.showStock(stock);
            }
        });

        JSplitPane verticalSplit = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT, chartCard, statCard);
        verticalSplit.setResizeWeight(0.5);
        verticalSplit.setDividerSize(6);

        JSplitPane mainSplit = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT, left, verticalSplit);
        mainSplit.setResizeWeight(0.5);
        mainSplit.setDividerSize(6);

        add(mainSplit);
    }


    /**
     * MODIFIES: this
     * EFFECTS : adds three demo stocks with fake price history so
     *           the GUI isn't empty the first time it runs
     */
    private void seedDemoStocks() {
        String[] tickers = { "AAPL", "MSFT", "TSLA"};
        for (String ticker : tickers) {
            Stock stock = new Stock(ticker);
            try {
                stock = CsvLoader.loadFromDataFolder(ticker);
            } catch(Exception e) {  
                JOptionPane.showMessageDialog(null, e.getMessage(), "Error!",JOptionPane.ERROR_MESSAGE);
                return;
            }
            portfolio.addStock(stock);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
