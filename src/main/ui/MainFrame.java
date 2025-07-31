package ui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

import model.PriceBar;
import model.Stock;
import model.Portfolio;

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

        PortfolioCard left = new PortfolioCard(portfolio);
        ChartCard chartCard = new ChartCard();
        StatsCard statCard = new StatsCard();

        // demo seed data
        seedDemoStocks();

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
     * private Stock dummyStock(String ticker) {
        Stock stock = new Stock(ticker);

        LocalDate today = LocalDate.now();

        for(int i = 0; i < 60; i++) {
            double price = 100 + Math.sin(i/6.0)*10;
            stock.addPriceBar(new PriceBar(today.minusDays(60-i), price, price, price, price));
        }

        return stock;
        
    }
    */

    /**
     * MODIFIES: this
     * EFFECTS : adds three demo stocks with fake price history so
     *           the GUI isn't empty the first time it runs
     */
    private void seedDemoStocks() {
        String[] tickers = { "AAPL", "MSFT", "TSLA" };
        for (String t : tickers) {
            Stock s = new Stock(t);
            LocalDate today = LocalDate.now();
            for (int i = 0; i < 60; i++) {
                double price = 100 + Math.sin(i / 6.0) * 10;
                s.addPriceBar(new PriceBar(today.minusDays(60 - i),
                                        price, price, price, price));
            }
            portfolio.addStock(s);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
