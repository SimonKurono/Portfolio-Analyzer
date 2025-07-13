package ui;

import model.*;
import java.util.*;

public class PortfolioApp {

    private Portfolio portfolio = new Portfolio();
    private Scanner scan = new Scanner(System.in);

    public PortfolioApp() { 
        runProgram(); 
    }


    private void runProgram() {
        while (true) {
            displayInputMenu();
            String cmd = scan.next().trim().toLowerCase();
            switch (cmd) {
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
                default:  System.out.println("That is not an option\n");
            }
        }
    }

    private void displayInputMenu() {

        System.out.println("Welcome to Stock Portfolio Analyzer!");
        System.out.println("[a] add a stock   [n] analyze a stock");
        System.out.println("[v] view portfolio [r] remove a stock");
        System.out.println("[q] quit");
        System.out.print("Select: ");
    }

    private void printSampleStocks() {
        System.out.println("1 → AAPL   2 → AMZN   3 → META");
        System.out.println("4 → MSFT   5 → TSLA   0 → cancel");
        System.out.print("# ");
    }

    private void addStock() {
        printSampleStocks();
        int choice = scan.nextInt();
        switch (choice) {
            case 1: 
                portfolio.addStock(new Stock("AAPL")); 
                break;
            case 2: 
                portfolio.addStock(new Stock("AMZN")); 
                break;
            case 3: 
                portfolio.addStock(new Stock("META")); 
                break;
            case 4: 
                portfolio.addStock(new Stock("MSFT")); 
                break;
            case 5: 
                portfolio.addStock(new Stock("TSLA")); 
                break;
            case 0: 
                return;
            default: 
                System.out.println("Invalid number\n"); 
                return;
        }
        System.out.println("✓ Stock added\n");
    }

    private void analyzeStock() {
        List<Stock> list = portfolio.getPortfolioList();
        if (list.isEmpty()) {
            System.out.println("(portfolio empty)\n");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%d → %s%n", i + 1, list.get(i).getTicker());
        }
        System.out.print("Choose (0 to cancel): ");
        int idx = scan.nextInt();
        if (idx <= 0 || idx > list.size()) {
            return;
        }
        Stock s = list.get(idx - 1);
        List<PriceBar> hist = s.getPriceHistory();
        if (hist.isEmpty()) {
            System.out.println("No price data for " + s.getTicker() + "\n");
            return;
        }

        System.out.printf("%s – avg: %.2f  max: %.2f  min: %.2f%n%n",
                s.getTicker(),
                s.getAvgClose(hist),
                s.getMaxClose(hist),
                s.getMinClose(hist));
        
    }

    private void viewPortfolio() {
        if (portfolio.getPortfolioList().isEmpty()) {
            System.out.println("(portfolio empty)\n");
            return;
        }
        System.out.println("Current portfolio:");
        int i = 1;
        for (Stock s : portfolio.getPortfolioList()) {
            System.out.printf("%d. %s%n", i++, s.getTicker());
        }
        
    }

    private void removeStock() {
        System.out.print("Ticker to remove (0 to cancel): ");
        String t = scan.next().trim().toUpperCase();
        if ("0".equals(t)) {
            return;
        }
        if (portfolio.contains(t)) {
            portfolio.removeStock(t);
            System.out.println("🗑  " + t + " removed\n");
        } else {
            System.out.println(t + " not found\n");
        }
        
    }

    private void quit() {
        System.out.println("Thank you for using the Stock Portfolio Analyzer!");
        scan.close();
    }

    private void clearScreen() { 
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
