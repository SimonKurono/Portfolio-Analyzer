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

import persistence.JsonReader;
import persistence.JsonWriter;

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
    private final Scanner scan = new Scanner(System.in);

    /**
     * EFFECTS: Runs program by calling preloadSamples and runProgram
     */
    public PortfolioApp() {
        preloadSamples();
        runProgram();
    }

    /**  
     * MODIFIES: this and menuMap
     * EFFECTS : reads the five sample CSV files from data and populates
     *           available with Stock objects, and
     *           builds a 1-based numeric menu in menuMap.  Any file that
     *           fails to load is skipped with a warning; the program continues.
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

    /** 
     * MODIFIES: this
     * EFFECTS : displays the main menu, accepts user commands, and dispatches
     *           until the user selects quits (q).  Runs indefinitely otherwise.
     */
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
                case "s":
                    savePortfolio();
                    break;
                case "l":
                    loadPortfolio();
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

    /**   
     * EFFECTS : prints the top-level command menu to the console.
     */
    private void displayMenu() {
        System.out.println();
        System.out.println("=== Stock Portfolio Analyzer ===");
        System.out.println("[a] add a stock     [n] analyze a stock    [v] view portfolio  [r] remove a stock");
        System.out.println("[s] save portfolio  [l] load portfolio     [q] quit");
        System.out.print("Select: ");
    }

    /**
     * REQUIRES: menuMap has been initialised by preloadSamples()   
     * EFFECTS : prints the list of sample tickers with numeric selectors and a
     *           0 for cancel
     */
    private void showAvailableMenu() {
        for (Map.Entry<Integer, String> entry : menuMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("0 -> cancel");
        System.out.print("# ");
    }

    /**
     * REQUIRES: user enters an integer from the available menu  
     * MODIFIES: this, portfolio  
     * EFFECTS : adds the chosen sample stock to the user portfolio unless the
     *           user cancels, enters an invalid number, or the ticker is
     *           already present. On success prints confirmation; otherwise
     *           prints an explanatory message.
     */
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

    /** 
     * EFFECTS : if the portfolio is empty, prints a notice.  Otherwise asks the
     *           user to select a stock by number, then prints the average,
     *           maximum, and minimum closing prices for that stock’s full
     *           history.  0 cancels this action
     */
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

    /**
     * REQUIRES: history is non-null   
     * EFFECTS : prints the ticker and basic statistics (average, max, min close)
     *           for the supplied Stock.  If history is empty,
     *           prints a message and returns without error.
     */
    private void printStats(Stock stock) {
        List<PriceBar> history = stock.getPriceHistory();
        if (history.isEmpty()) {
            System.out.println("No price data for " + stock.getTicker() + "\n");
            return;
        }

        System.out.printf(
                "%s - avg: %.2f  max: %.2f  min: %.2f%n%n",
                    stock.getTicker(),
                    stock.getAvgClose(history),
                    stock.getMaxClose(history),
                    stock.getMinClose(history)
        );
    }

    /**
     * REQUIRES: stockList is non-null   
     * EFFECTS : prints each ticker in stockList numbered from 1.
     */
    private void printTickers(List<Stock> stockList) {
        for (int i = 0; i < stockList.size(); i++) {
            System.out.println((i + 1) + " -> " + stockList.get(i).getTicker());
        }
    }

    /**  
     * EFFECTS : lists every ticker currently in the user’s portfolio, or prints
     *           “(portfolio empty)” if none are present.
     */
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

    /**
     * REQUIRES: user types an uppercase ticker or 0 to cancel  
     * MODIFIES: this, portfolio
     * EFFECTS : removes the matching stock from the portfolio if present.
     *           Cancels if 0 inputted. Prints confirmation or “not found”.
     */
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

    /**
     * MODIFIES: filesystem
     * EFFECTS : Saves current portfolio as JSON to data file
     */
    private void savePortfolio() {
        try {
            JsonWriter writer = new JsonWriter("data/portfolio.json");
            writer.open();
            writer.write(portfolio);
            writer.close();

            System.out.println("Portfolio successfully saved!");

        } catch (Exception e) {
            System.out.println("Failed to save portfolio:");
            System.out.println("Error message: " + e.getMessage());
        }
    }

    /**
     * REQUIRES: data/portfolio.json exists and is valid JSON
     * MODIFIES: this.portfolio
     * EFFECTS : loads a portfolio from data/portfolio.json,
     *           replacing the old one
     */
    private void loadPortfolio() {
        try {
            JsonReader reader = new JsonReader("data/portfolio.json");
            Portfolio loaded = reader.read();

            portfolio.clear();
            for (Stock stock : loaded.getPortfolioList()) {
                portfolio.addStock(stock);
            }

            System.out.println("Portfolio loaded");

        } catch (Exception e) {
            System.out.println("Failed to load portfolio:");
            System.out.println("Error message: " + e.getMessage());
        }
    }
    
    /**
     * MODIFIES: scan 
     * EFFECTS : prints a message to end the program and closes scanner
     */
    private void quit() {
        System.out.println("Thank you for using the Stock Portfolio Analyzer!");
        scan.close();
    }

    /**
     * MODIFIES: scan
     * EFFECTS : returns the next integer from the scanner,
     *           until a valid integer is entered.
     */
    private int safeInt() {
        while (!scan.hasNextInt()) {
            scan.next();
            System.out.print("Enter a number: ");
        }
        return scan.nextInt();
    }
}