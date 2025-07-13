package ui;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import model.CsvLoader;
import model.Portfolio;
import model.Stock;
import model.PriceBar;

/**
 * Console user-interface for Phase 1 of the Stock Portfolio Analyzer.
 * 
 * Five sample tickers (AAPL, AMZN, META, MSFT, TSLA) are pre-loaded into an
 * available list. The user’s personal portfolio starts empty; they can
 * import any sample stock on demand.
 * 
 */
public final class PortfolioApp {

    private static final String[] SAMPLE_TICKERS = {
        "AAPL", "AMZN", "META", "MSFT", "TSLA"
    };

    private final Map<Integer, String> menuMap = new LinkedHashMap<>();   
    private final Map<String, Stock> available  = new HashMap<>();      

    private final Portfolio portfolio = new Portfolio();                  
    private final Scanner   scan      = new Scanner(System.in);

    public PortfolioApp() {
        preloadSamples();
        runProgram();
    }

    /**
     * Loads the five sample tickers from the data folder into the
     * map.
     */
    private void preloadSamples() {
        int index = 1;
        for (String ticker : SAMPLE_TICKERS) {
            try {
                Stock stock = CsvLoader.loadFromDataFolder(ticker);
                available.put(ticker, stock);
                menuMap.put(index, ticker);
                index++;
            } catch (IOException e) {
                System.out.println("Warning: could not load " + ticker + ": " + e.getMessage());
            }
        }
    }

    @SuppressWarnings("methodlength")
    private void runProgram() {
        while (true) {
            displayMenu();
            String command = scan.next().toLowerCase();
            switch (command) {
                case "a":
                    addStock();
                    break;
                case "n":
                    analyzeStock();
                    break;
                case "v":
                    viewPortfolio();
                    break;
                case "r":
                    removeStock();
                    break;
                case "q":
                    quit();
                    return;
                default:
                    System.out.println("Unknown option\n");
                    break;
            }
        }
    }

    private void displayMenu() {
        System.out.println();
        System.out.println("=== Stock Portfolio Analyzer ===");
        System.out.println("[a] add a stock    [n] analyze a stock");
        System.out.println("[v] view portfolio [r] remove a stock");
        System.out.println("[q] quit");
        System.out.print("Select: ");
    }

    private void showAvailableMenu() {
        for (Map.Entry<Integer, String> entry : menuMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("0 -> cancel");
        System.out.print("# ");
    }

    private void addStock() {
        showAvailableMenu();
        int choice = safeInt();
        if (choice == 0) {
            return;
        }
        String ticker = menuMap.get(choice);
        if (ticker == null) {
            System.out.println("Invalid number\n");
            return;
        }
        if (portfolio.contains(ticker)) {
            System.out.println(ticker + " already in portfolio\n");
            return;
        }
        try {
            portfolio.addStock(CsvLoader.loadFromDataFolder(ticker));
            System.out.println("Added " + ticker + "\n");
        } catch (IOException e) {
            System.out.println("Could not load " + ticker + ": " + e.getMessage());
        }
    }

    private void analyzeStock() {
        List<Stock> stockList = portfolio.getPortfolioList();
        if (stockList.isEmpty()) {
            System.out.println("(portfolio empty)\n");
            return;
        }
        printTickers(stockList);

        System.out.print("Choose (0 to cancel): ");
        int index = safeInt();
        if (index == 0 || index > stockList.size()) {
            return;
        }

        Stock stock = stockList.get(index - 1);
        printStats(stock);
        
    }

    /*
    * helper for analyzeStock
    */
    private void printStats(Stock stock) {
        List<PriceBar> history = stock.getPriceHistory();
        if (history.isEmpty()) {
            System.out.println("No price data for " + stock.getTicker() + "\n");
            return;
        }

        System.out.printf(
                "%s – avg: %.2f  max: %.2f  min: %.2f%n%n",
                    stock.getTicker(),
                    stock.getAvgClose(history),
                    stock.getMaxClose(history),
                    stock.getMinClose(history)
        );
    }

    /*
    * helper for analyzeStock
    */
    private void printTickers(List<Stock> stockList) {
        for (int i = 0; i < stockList.size(); i++) {
            System.out.println((i + 1) + " -> " + stockList.get(i).getTicker());
        }
    }

    private void viewPortfolio() {
        List<Stock> list = portfolio.getPortfolioList();
        if (list.isEmpty()) {
            System.out.println("(portfolio empty)\n");
            return;
        }
        System.out.println("Current portfolio:");
        int counter = 1;

        for (Stock stock : list) {
            System.out.println(counter + ". " + stock.getTicker());
            counter++;
        }
        System.out.println();
    }

    private void removeStock() {
        System.out.print("Please type the exact Ticker to remove (0 to cancel): ");
        String ticker = scan.next().toUpperCase();
        if ("0".equals(ticker)) {
            return;
        }
        if (portfolio.contains(ticker)) {
            portfolio.removeStock(ticker);
            System.out.println("Removed " + ticker + "\n");
        } else {
            System.out.println(ticker + " not found\n");
        }
    }

    private void quit() {
        System.out.println("Thank you for using the Stock Portfolio Analyzer!");
        scan.close();
    }

    private int safeInt() {
        while (!scan.hasNextInt()) {
            scan.next();
            System.out.print("Enter a number: ");
        }
        return scan.nextInt();
    }
}